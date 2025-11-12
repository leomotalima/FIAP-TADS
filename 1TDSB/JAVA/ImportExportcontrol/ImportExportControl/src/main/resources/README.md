Checkpoint 2
RM 557851 LEO MOTA LIMA
DISCIPLINA: JAVA ADVANCED
PROFESSOR: LUIS ROBERTO GUERREIRO LOPES

Obs.: O print efetuado  do Postman estão dentro desse diretório: ImportExportcontrol\ImportExportControl\src\main\resources

1)Foi gerado um projeto Maven utilizando o Spring Initializr para o desenvolvimento da API de operações de importação e exportação entre empresas de aviação. O projeto foi configurado com as dependências essenciais, incluindo Spring Web, Spring Data JPA, Spring Boot DevTools, H2 Database e Lombok, proporcionando uma base eficiente para o desenvolvimento da aplicação.

2)Foram criadas as seguintes camadas no projeto:

3) Camada Model: Contém as entidades do sistema, como documento, empresa, endereco, exportacao, importacao, operacao, operacaoid e transporte. Para o endereço, foi utilizado o @Embedded para embutir a classe de endereço nas entidades, e a chave composta foi implementada com @IdClass ou @EmbeddedId, conforme necessário. A herança foi tratada com a anotação @Inheritance, utilizando a estratégia adequada para operações de importação e exportação. Os relacionamentos entre entidades, como @OneToMany e @ManyToOne, foram configurados para representar a associação entre as entidades.

4) Camada Controller: Foram gerados os controllers documento, empresa, operacao e transporte, responsáveis por gerenciar as requisições HTTP e fornecer os endpoints para as operações relacionadas a essas entidades.

5) Camada Service: Foram gerados os serviços documento, empresa, operacao e transporte, que contêm a lógica de negócios para cada entidade, validando dados, transformando informações e interagindo com os repositórios.

6) Camada Repository: Foram criados os repositórios documento, empresa, operacao e transporte, responsáveis pela interação com o banco de dados para realizar operações de CRUD utilizando o Spring Data JPA. A paginação foi implementada com Pageable no endpoint de listagem de operações. Também foram implementadas consultas personalizadas usando @Query e @Query(nativeQuery = true) em pelo menos dois repositórios.

7) Camada DTO (Data Transfer Object): Para garantir uma separação clara entre a camada de persistência e a camada de apresentação, foram criados DTOs (Data Transfer Objects). Esses objetos são utilizados para transferir dados entre as camadas de forma otimizada, evitando o carregamento excessivo de dados e garantindo maior controle sobre os dados que são expostos nas APIs.

8) Camada Exception: Para garantir a robustez da aplicação, foram tratadas exceções personalizadas, como "recurso não encontrado" e "dados inválidos", na camada de exceções.

Banco de Dados (H2): A configuração do banco de dados foi realizada utilizando o H2 Database, que oferece um banco de dados em memória leve para desenvolvimento. A configuração foi feita no arquivo application.properties, e a aplicação foi configurada para se conectar a esse banco para testes e desenvolvimento local.

9) Requisições via Postman