# Projeto Acadêmico MongoDB

Projeto acadêmico em Java com Spring Boot e MongoDB que compara o paradigma orientado a documentos com o relacional. A API implementa um sistema de **usuários**, **publicações** e **comentários**, com operações de CRUD, consultas por texto e por período, e discute as decisões de design de um banco de dados orientado a documentos (como embutir objetos em vez de criar relacionamentos).

## Tecnologias

- Java
- Spring Boot (Spring Web e Spring Data MongoDB)
- MongoDB
- Maven
- Postman (testes das requisições)
- Eclipse / Spring Tool Suite

## Estrutura do projeto

```
br.com.projetoacademicomongodb
├── config            # Configuração e carga inicial de dados (Instancia)
├── dominio           # Entidades: Usuario, Publicacao, Comentario
├── dto               # Objetos de transferência de dados (UsuarioDto)
├── repositorio       # Interfaces de acesso ao MongoDB
├── services          # Regras de negócio
│   └── exception     # Exceções de negócio (ObjectNotFoundException)
└── resources         # Endpoints REST
    ├── exception     # Tratamento de erros da API
    └── util          # Utilitários (decodificação de parâmetros e datas)
```

## Modelo de dados

- **Usuario:** `idUsuario`, `nomeUsuario`, `emailUsuario`
- **Publicacao:** `dataPublicacao`, `tituloPublicacao`, `corpoPublicacao`, `autorPublicacao` (dados do autor embutidos) e `comentarios` (lista de comentários embutida)

Exemplo de documento de publicação no MongoDB:

```json
{
  "dataPublicacao": "2018-03-23T00:00:00.000Z",
  "tituloPublicacao": "Bom dia",
  "corpoPublicacao": "Acordei feliz hoje!",
  "autorPublicacao": { "...": "..." },
  "comentarios": [ { "...": "..." } ]
}
```

## Como executar

**Pré-requisitos:** JDK instalado, Maven (ou o `mvnw` incluído no projeto) e um MongoDB em execução na máquina.

1. Clone o repositório:
   ```bash
   git clone https://github.com/AcmeloFerreira777/ProjetoAcademicoMongodb.git
   ```
2. Confira a conexão com o MongoDB em `src/main/resources/application.properties`.
3. Execute a aplicação:
   ```bash
   ./mvnw spring-boot:run
   ```
   Ou rode a classe `ProjetoAcademicoMongodbApplication` pela IDE.
4. A API ficará disponível em `http://localhost:8080`.

> A classe `Instancia` recria os dados de exemplo toda vez que a aplicação inicia. Por isso, os **ids mudam a cada reinício**: faça um `GET /usuarios/listar` para pegar os ids atuais antes de testar.

## Endpoints

Nesta API, os parâmetros de busca são enviados no **body (JSON)** das requisições, e não na URL.

### Usuários (`/usuarios`)

| Método | Rota | Body | Descrição |
|---|---|---|---|
| GET | `/usuarios/listar` | — | Lista todos os usuários |
| GET | `/usuarios/{id}` | — | Busca um usuário pelo id na URL |
| POST | `/usuarios/listarPorId` | `{"id": "..."}` | Busca um usuário pelo id enviado no body |
| POST | `/usuarios/inserirUsuario` | `UsuarioDto` | Cria um usuário |
| POST | `/usuarios/atualizarUsuario` | `UsuarioDto` com `idUsuario` | Atualiza nome e e-mail de um usuário |
| POST | `/usuarios/excluirPorId` | `{"id": "..."}` | Exclui um usuário |

### Publicações (`/publicacoes`)

| Método | Rota | Body | Descrição |
|---|---|---|---|
| POST | `/publicacoes/buscarPublicacaoPorTitulo` | `{"titulo": "bom dia"}` | Busca publicações cujo título contém o texto |
| POST | `/publicacoes/buscaCompleta` | ver abaixo | Busca por texto e período de datas |

<!-- Complete aqui as demais rotas de publicações e a busca de publicações por usuário, conforme o seu código. -->

**Exemplo de busca completa:** procura o texto no título, no corpo e nos comentários, dentro do período informado. As datas usam o formato `ano-mês-dia`.

```json
{
  "texto": "bom dia",
  "dataMinima": "2018-03-01",
  "dataMaxima": "2018-03-31"
}
```

Se `texto` for omitido, a busca considera todos os textos. Se as datas forem omitidas ou inválidas, a busca usa um período padrão (de 1970 até hoje).

## Tratamento de erros

Quando um id não existe, o serviço lança a `ObjectNotFoundException` ("Objeto não encontrado"), que a API deve devolver como **404** em um formato padronizado (`StandardError`, com `timestamp`, `status`, `error`, `message` e `path`).

## Testes com o Postman

As requisições estão organizadas em duas coleções, **Usuários** e **Publicações**.

<!-- Adicione aqui os prints do Postman, por exemplo: -->
<!-- ![Listar usuários](docs/img/listar-usuarios.png) -->
<!-- ![Busca completa](docs/img/busca-completa.png) -->

## Autora

**Ana Carolina Melo**
[GitHub](https://github.com/AcmeloFerreira777)
