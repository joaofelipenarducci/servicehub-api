# ServiceHub API

API REST desenvolvida em Java e Spring Boot para gerenciamento de usuários, autenticação e controle de acesso.

## Tecnologias

- Java 21
- Spring Boot 4.1.1
- Spring Security
- JWT (JSON Web Token)
- BCrypt
- PostgreSQL 16
- Spring Data JPA
- Flyway
- Docker e Docker Compose
- Swagger/OpenAPI
- Maven

## Funcionalidades

- Cadastro de usuários.
- Listagem de usuários.
- Busca de usuários por ID.
- Atualização e exclusão de usuários.
- Cadastro de usuários com perfis CLIENT e PROVIDER.
- Login e geração de tokens JWT.
- Validação de tokens de autenticação.
- Controle de acesso conforme o perfil do usuário.
- Validação e sanitização de dados.
- Tratamento global de erros.

## Segurança

A aplicação utiliza Spring Security para proteger os endpoints e controlar as permissões dos usuários.

As senhas são armazenadas com hash BCrypt, evitando o armazenamento em texto puro. A autenticação é realizada por meio de tokens JWT, que são gerados após o login e validados nas requisições protegidas.

O sistema também diferencia erros de autenticação e autorização, retornando respostas HTTP padronizadas:

- **401 Unauthorized:** quando o usuário não está autenticado ou apresenta um token inválido.
- **403 Forbidden:** quando o usuário está autenticado, mas não possui permissão para acessar determinado recurso.

As respostas desses erros utilizam o formato ProblemDetail.

## Pré-requisitos

Antes de executar o projeto, instale:

- [Git](https://git-scm.com/)
- [Docker Desktop](https://www.docker.com/products/docker-desktop/)

Certifique-se de que o Docker Desktop esteja em execução.

## Como executar

### 1. Clonar o repositório

```bash
git clone https://github.com/joaofelipenarducci/servicehub-api.git
```

### 2. Acessar a pasta do projeto

```bash
cd servicehub-api
```

### 3. Iniciar a aplicação

```bash
docker compose up --build -d
```

O Docker Compose construirá a imagem da API e iniciará os contêineres da aplicação e do PostgreSQL. As migrações do banco de dados serão executadas automaticamente pelo Flyway.

## Endpoints principais

| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/api/v1/info` | Informações da API |
| POST | `/api/v1/auth/register` | Cadastro de usuários |
| POST | `/api/v1/auth/login` | Autenticação e geração de JWT |
| GET | `/api/users` | Listagem de usuários |
| GET | `/api/users/{id}` | Busca de usuário por ID |

As rotas protegidas exigem autenticação por meio do cabeçalho:

```http
Authorization: Bearer SEU_TOKEN_JWT
```

## Acessar a aplicação

Após a inicialização, os serviços estarão disponíveis nos seguintes endereços:

| Serviço | Endereço |
|---|---|
| API REST | http://localhost:8090 |
| Swagger UI | http://localhost:8090/swagger-ui/index.html |
| PostgreSQL | localhost:5432 |

O Swagger UI permite visualizar e testar os endpoints disponíveis na API.

## Comandos úteis

### Verificar o estado dos contêineres

```bash
docker compose ps
```

### Consultar os logs

```bash
docker compose logs -f
```

Para sair da visualização dos logs, pressione `Ctrl + C`. Isso não encerra os contêineres.

### Parar os contêineres

```bash
docker compose down
```

Os dados do PostgreSQL ficam armazenados em um volume Docker e são preservados ao executar `docker compose down`.

Para remover também o volume e os dados armazenados, utilize:

```bash
docker compose down -v
```

**Atenção:** esse último comando apaga os dados persistidos do banco de dados.

## Observações

- O Docker Desktop precisa estar em execução para iniciar a aplicação.
- Na primeira execução, o Docker poderá precisar baixar imagens e construir a aplicação, o que pode levar alguns minutos.
- O Flyway executa automaticamente as migrações disponíveis no projeto.
- O login retorna um token JWT que deve ser utilizado nas requisições protegidas.
- Os perfis CLIENT e PROVIDER possuem permissões distintas.
- Os dados de um banco anterior não são transferidos automaticamente para um novo ambiente.
