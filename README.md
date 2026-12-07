# Projeto Acadêmico MongoDB

Projeto acadêmico em Java com Spring Boot e MongoDB que compara o paradigma orientado a documentos com o relacional. A API implementa um sistema de **usuários**, **publicações** e **comentários**, com operações de CRUD, consultas por título e por texto dentro de um período, e mostra na prática decisões de design de um banco orientado a documentos: quando **embutir** objetos em um documento e quando usar **referências** entre documentos.

## Tecnologias

- Java 25
- Spring Boot 4.2.0 (Spring Web MVC e Spring Data MongoDB)
- MongoDB
- Maven (com Maven Wrapper)
- Postman (testes das requisições)

## Estrutura do projeto

```
br.com.projetoacademicomongodb
├── config            # Instacia: carga inicial de dados de exemplo
├── dominio           # Entidades: Usuario e Publicacao
├── dto               # UsuarioDto, AutorDto e ComentarioDto
├── repositorio       # Interfaces de acesso ao MongoDB
├── services          # Regras de negócio
│   └── exception     # ObjectNotFoundException
└── resources         # Endpoints REST
    ├── exception     # TratadorExcecoesResource e ErroPadrao
    └── util          # URL: utilitários de texto e data
```

## Modelo de dados

| Coleção | Campos |
|---|---|
| `usuario` | `idUsuario`, `nomeUsuario`, `emailUsuario`, `publicacoes` |
| `publicacao` | `idPublicacao`, `dataPublicacao`, `tituloPublicacao`, `corpoPublicacao`, `autorPublicacao`, `comentarios` |

**Decisões de design:**

- **Referência (`@DBRef`):** o usuário guarda a lista de `publicacoes` como referências a documentos da coleção de publicações.
- **Embutido:** a publicação guarda dentro do próprio documento o `autorPublicacao` (`AutorDto`, com id e nome) e a lista de `comentarios` (`ComentarioDto`, com texto, data e autor). Assim, uma única leitura traz a publicação completa, sem precisar de joins.

Exemplo de documento de publicação:

```json
{
  "dataPublicacao": "2018-03-23T00:00:00.000Z",
  "tituloPublicacao": "Bom dia",
  "corpoPublicacao": "Acordei feliz hoje!",
  "autorPublicacao": { "idAutor": "...", "nomeAutor": "Maria Brown" },
  "comentarios": [
    {
      "textoComentario": "Tenha um ótimo dia!",
      "dataComentario": "2018-03-23T00:00:00.000Z",
      "autor": { "idAutor": "...", "nomeAutor": "Alex Green" }
    }
  ]
}
```

## Como executar

**Pré-requisitos:** JDK 25 e MongoDB em execução em `localhost:27017`.

1. Clone o repositório e entre na pasta do projeto:
   ```bash
   git clone https://github.com/AcmeloFerreira777/ProjetoAcademicoMongodb.git
   cd ProjetoAcademicoMongodb/ProjetoAcademicoMongodb
   ```
2. A conexão está configurada em `src/main/resources/application.properties`:
   ```properties
   spring.mongodb.uri=mongodb://localhost:27017/workshop_mongo
   ```
3. Execute a aplicação:
   ```bash
   ./mvnw spring-boot:run
   ```
   No Windows, use `mvnw.cmd spring-boot:run`. Também é possível rodar a classe `ProjetoAcademicoMongodbApplication` pela IDE.
4. A API ficará disponível em `http://localhost:8080`.

> **Dados de exemplo:** a classe `Instacia` apaga e recria os dados toda vez que a aplicação inicia, com 3 usuários (Maria Brown, Alex Green e Bob Grey), 2 publicações da Maria e 3 comentários. Como o MongoDB gera ids novos a cada execução, **os ids mudam a cada reinício**. Use `GET /usuarios/buscarUsuario` para pegar os ids atuais antes de testar.

## Endpoints

Nesta API, os dados de busca, exclusão e atualização são enviados no **body (JSON)** das requisições, e não na URL.

### Usuários (`/usuarios`)

| Método | Rota | Body | Resposta |
|---|---|---|---|
| GET | `/usuarios/buscarUsuario` | — | `200` com a lista de usuários |
| POST | `/usuarios/buscarUsuarioPorId` | `{"id": "..."}` | `200` com o usuário |
| POST | `/usuarios/inserirUsuario` | `{"nomeUsuario": "...", "emailUsuario": "..."}` | `201 Created` |
| POST | `/usuarios/atualizarUsuario` | `{"idUsuario": "...", "nomeUsuario": "...", "emailUsuario": "..."}` | `204 No Content` |
| POST | `/usuarios/excluirPorId` | `{"id": "..."}` | `204 No Content` |
| POST | `/usuarios/buscarPublicacaoPorUsuario` | `{"id": "..."}` | `200` com as publicações do usuário |

### Publicações (`/publicacoes`)

| Método | Rota | Body | Resposta |
|---|---|---|---|
| POST | `/publicacoes/buscarPublicacaoPorId` | `{"id": "..."}` | `200` com a publicação |
| POST | `/publicacoes/buscarPublicacaoPorTitulo` | `{"titulo": "bom dia"}` | `200` com as publicações cujo título contém o texto (sem diferenciar maiúsculas de minúsculas) |
| POST | `/publicacoes/consultaCompleta` | ver abaixo | `200` com as publicações encontradas |

### Consulta completa

Procura o texto no **título**, no **corpo** e nos **comentários** das publicações, dentro de um período de datas. As datas usam o formato `ano-mês-dia`.

```json
{
  "texto": "bom dia",
  "dataMinima": "2018-03-01",
  "dataMaxima": "2018-03-31"
}
```

- Se `texto` for omitido, a busca considera qualquer texto.
- Se `dataMinima` for omitida ou inválida, usa 01/01/1970.
- Se `dataMaxima` for omitida ou inválida, usa a data de hoje.
- A data máxima inclui o dia inteiro: o serviço soma 24 horas a ela antes de consultar.

## Tratamento de erros

Quando um id não existe, o serviço lança a `ObjectNotFoundException`, que o `TratadorExcecoesResource` converte em uma resposta **404** no formato `ErroPadrao`:

```json
{
  "carimboDataHora": 1796681389038,
  "status": 404,
  "erro": "Não encontrado",
  "mensagem": "Objeto não encontrado",
  "caminho": "/usuarios/buscarUsuarioPorId"
}
```

## Testes com o Postman

As requisições estão organizadas em duas coleções, **Usuários** e **Publicações**, com uma requisição para cada endpoint acima.

<!-- Adicione aqui os prints do Postman, por exemplo: -->
<!-- ![Buscar usuários](docs/img/buscar-usuarios.png) -->
<!-- ![Consulta completa](docs/img/consulta-completa.png) -->

## Autora

**Ana Carolina Melo**
[GitHub](https://github.com/AcmeloFerreira777)
