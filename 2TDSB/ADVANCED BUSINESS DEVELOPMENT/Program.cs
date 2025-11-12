using System.ComponentModel;
using System.Threading.RateLimiting;
using Asp.Versioning;
using IdempotentAPI.Cache.DistributedCache.Extensions.DependencyInjection;
using IdempotentAPI.Core;
using IdempotentAPI.Extensions.DependencyInjection;
using IdempotentAPI.MinimalAPI;
using Microsoft.AspNetCore.RateLimiting;
using Microsoft.EntityFrameworkCore;
using Scalar.AspNetCore;
using TodoApp;
using System.Text.Json.Serialization;
using Asp.Versioning.Conventions;

var lista = new List<Todo>();

var builder = WebApplication.CreateBuilder(args);

#region  Database

builder.Services.AddDbContext<TodoDb>(options =>
   // options.UseOracle(builder.Configuration.GetConnectionString("OracleFiap")));
    options.UseInMemoryDatabase("TodoList"));

#endregion

// Configuração do JSON serializer para lidar com referências circulares
builder.Services.Configure<Microsoft.AspNetCore.Http.Json.JsonOptions>(options =>
{
    options.SerializerOptions.ReferenceHandler = ReferenceHandler.IgnoreCycles;
    options.SerializerOptions.WriteIndented = true;
});

#region RateLimit
builder.Services.AddRateLimiter(options =>
{
    options.RejectionStatusCode = StatusCodes.Status429TooManyRequests;
    options.AddFixedWindowLimiter(policyName: "fixed", opt =>
    {
        opt.PermitLimit = 10;
        opt.Window = TimeSpan.FromSeconds(60);
        opt.QueueProcessingOrder = QueueProcessingOrder.OldestFirst;
        opt.QueueLimit = 0; // Define como 0 para não enfileirar nenhuma requisição
    });
});
#endregion

builder.Services.AddDatabaseDeveloperPageExceptionFilter();

#region  Versioning

builder.Services.AddApiVersioning(options =>
{
    options.DefaultApiVersion = new ApiVersion(1, 0);
    options.AssumeDefaultVersionWhenUnspecified = true;
    options.ReportApiVersions = true;
    options.ApiVersionReader = new HeaderApiVersionReader("X-Api-Version");
});
#endregion

#region Idempotency

// Configuração do IdempotentAPI com opções personalizadas para evitar problemas de serialização
builder.Services.AddIdempotentMinimalAPI(new IdempotencyOptions
{
    // Evita serializar parâmetros complexos que podem conter referências circulares
    DistributedCacheKeysPrefix = "TodoApp_",
    ExpiresInMilliseconds = 3600000, // 1 hora
    HeaderKeyName = "Idempotency-Key",
    IsIdempotencyOptional = false
});
builder.Services.AddDistributedMemoryCache();
builder.Services.AddIdempotentAPIUsingDistributedCache();
#endregion

#region  Scalar/Swagger/OpenApi

builder.Services.AddOpenApi();
#endregion

#region  CORS

builder.Services.AddCors(options =>
{
    options.AddDefaultPolicy(opt =>
    {
        opt.AllowAnyOrigin();
        opt.AllowAnyMethod(); //permite que você faça requisições de qualquer método (GET, POST, PUT, DELETE)
        opt.AllowAnyHeader();
        opt.WithExposedHeaders("Content-Type", "Accept", "X-API-Key");
    });
});
#endregion

var app = builder.Build();

if (app.Environment.IsDevelopment())
{
    app.MapOpenApi();
    app.MapScalarApiReference();
}

app.UseRateLimiter();
app.UseCors();

// var apiVersionSet = app.NewApiVersionSet()
//     .HasApiVersion(new ApiVersion(1))
//     .HasApiVersion(new ApiVersion(2))
//     .Build();

var apiVersionSet = app.NewApiVersionSet()
    .HasApiVersions(new List<ApiVersion> {
        new ApiVersion(1, 0), 
        new ApiVersion(2, 0)
    }).Build();

app.MapGet("/", () => "Hello World!")
    .WithName("greetings")
    .WithApiVersionSet(apiVersionSet)
    .MapToApiVersion(1, 0)
    .RequireRateLimiting("fixed");
    //.ExcludeFromDescription();

var todogroup = app.MapGroup("/todoitems")
    .WithApiVersionSet(apiVersionSet)
    .MapToApiVersion(1,0)
    .WithTags("todo");

todogroup.MapGet("/",  async (TodoDb db) => await db.Todos.ToListAsync())
    .WithSummary("Retorna a lista de todas as tarefas")
    .WithDescription("Retorno a lista de todas as tarefas cadastradas no sistema, " +
                     "incluindo tarefas completas e incompletas, este método não é paginado, " +
                     "o que pode ocorrer em momentos de lentidão dependendo do número de tarefas cadastradas.");

app.MapGet("/todoitems/",  async (TodoDb db, HttpContext ctx) => {
    var results =  await db.Todos.ToListAsync();
    ctx.Response.Headers.Append("X-Total-Count", results.Count.ToString());
    return Results.Ok(results);
    })
    .WithApiVersionSet(apiVersionSet)
    .MapToApiVersion(2,0)
    .WithSummary("Retorna a lista de todas as tarefas")
    .WithDescription("Retorno a lista de todas as tarefas cadastradas no sistema, " +
                     "incluindo tarefas completas e incompletas, este método não é paginado, " +
                     "o que pode ocorrer em momentos de lentidão dependendo do número de tarefas cadastradas.");


todogroup.MapGet("/complete", async (TodoDb db) => 
    await db.Todos.Where(todo => todo.IsComplete).ToListAsync());

todogroup.MapGet("/{id}", async ([Description("Identificador único da tarefa")] int id, TodoDb db) => 
    await db.Todos.FindAsync(id) is {} todo 
        ? Results.Ok(todo) 
        : Results.NotFound()
).WithSummary("Retorna uma tarefa pelo id")
.WithDescription("Retorna uma tarefa pelo Id, caso não exista, retorna um erro 404.")
.Produces<Todo>(StatusCodes.Status200OK)
.Produces(StatusCodes.Status404NotFound)
.Produces(StatusCodes.Status400BadRequest);

todogroup.MapGet("/static", () => lista);

todogroup.MapPost("/", async (TodoModel todoModel) =>
    {
        // Resolve the DbContext via app.Services (kept out of delegate parameters to avoid circular serialization by IdempotentAPI)
        using var scope = app.Services.CreateScope();
        var db = scope.ServiceProvider.GetRequiredService<TodoDb>();

        var todo = new Todo
        {
            Title = todoModel.Title,
            IsComplete = todoModel.IsComplete
        };

        db.Todos.Add(todo);
        await db.SaveChangesAsync();
        return Results.Created($"/todoitems/{todo.Id}", todo);
    })
    .Accepts<TodoModel>("application/json","application/xml")
    .AddEndpointFilter<IdempotentAPIEndpointFilter>()
    .WithSummary("Adiciona uma nova tarefa")
    .Produces<Todo>(StatusCodes.Status201Created);


todogroup.MapPut("/{id}", async (int id, Todo todo, TodoDb db) =>
{
    if (await db.Todos.FindAsync(id) is { } existingTodo)
    {
        existingTodo.Title = todo.Title;
        existingTodo.IsComplete = todo.IsComplete;
        await db.SaveChangesAsync();
        return Results.NoContent();
    }

    return Results.NotFound();
});

todogroup.MapDelete("/{id}", async (int id, TodoDb db) =>
{
    if (await db.Todos.FindAsync(id) is { } existingTodo)
    {
        db.Todos.Remove(existingTodo);
        await db.SaveChangesAsync();
        return Results.NoContent();
    }

    return Results.NotFound();
});

app.Run();