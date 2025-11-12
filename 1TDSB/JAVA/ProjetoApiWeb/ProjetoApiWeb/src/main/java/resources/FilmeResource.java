package resources;



import java.util.List;

import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriBuilder;
import javax.ws.rs.core.UriInfo;

import model.bo.FilmeBO;
import model.vo.Filme;

@Path("/filmes")
public class FilmeResource {

    private FilmeBO filmeBO = new FilmeBO();

    // Inserir filme (POST)
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response inserirFilme(Filme filme, @Context UriInfo uriInfo) {
        try {
            filmeBO.inserirFilme(filme);
            UriBuilder builder = uriInfo.getAbsolutePathBuilder();
            builder.path(Integer.toString(filme.getId())); // Define o ID do filme na URI
            return Response.created(builder.build()).build(); // Retorna 201 Created com a URI do novo recurso
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST).entity(e.getMessage()).build(); // Retorna 400 Bad Request se ocorrer erro de validação
        }
    }

    // Atualizar filme (PUT)
    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response atualizarFilme(Filme filme, @PathParam("id") int id) {
        filme.setId(id); // Define o ID para garantir a atualização do filme correto
        boolean atualizado = filmeBO.atualizarFilme(filme);
        if (atualizado) {
            return Response.ok().build(); // Retorna 200 OK se a atualização foi bem-sucedida
        } else {
            return Response.status(Response.Status.NOT_FOUND).build(); // Retorna 404 Not Found se o filme não foi encontrado
        }
    }

    // Deletar filme (DELETE)
    @DELETE
    @Path("/{id}")
    public Response deletarFilme(@PathParam("id") int id) {
        filmeBO.deletarFilme(id);
        return Response.noContent().build(); // Retorna 204 No Content após a exclusão
    }

    // Listar todos os filmes (GET)
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Filme> listarFilmes() {
        return filmeBO.listarFilmes(); // Retorna a lista de filmes em formato JSON
    }

    // Buscar filme por ID (GET)
    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response buscarFilmePorId(@PathParam("id") int id) {
        Filme filme = filmeBO.buscarFilmePorId(id);
        if (filme != null) {
            return Response.ok(filme).build(); // Retorna 200 OK com o filme encontrado
        } else {
            return Response.status(Response.Status.NOT_FOUND).build(); // Retorna 404 Not Found se o filme não foi encontrado
        }
    }
}
