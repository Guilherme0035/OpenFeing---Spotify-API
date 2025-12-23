# Spotify API Integration com Spring Boot e OpenFeign


Este é meu primeiro projeto utilizando Spring Boot com OpenFeign para consumo de APIs externas!
O objetivo é integrar com a API do Spotify, realizando autenticação via OAuth 2.0 (Client Credentials) e consumindo o endpoint de novos lançamentos de álbuns (/v1/browse/new-releases).
Além disso, implementei documentação da API com Swagger/OpenAPI para facilitar testes e visualização.
## Tecnologias Utilizadas

- **Spring Boot 2**
- **OpenFeign**
- **RestTemplate**
- **Swagger**
- **Maven**


## Praticas adotadas

- **SOLID**
- **DRY**
- **KISS**


## API

A API oferece endpoints para autenticação e consulta de novos lançamentos do Spotify. A documentação completa pode ser acessada via Swagger UI:[Swagger UI](http://localhost:8080/swagger-ui.html) 


### Endpoints Principais

- **POST TOKEN**
- `http://localhost:8080/spotify/api/token` - Adquirir token

- **GET ALBUM RELEASES**
- `http://localhost:8080/spotify/api/albums` - Listar lançamento de albums


## Como Rodar a Aplicação

1. **Clone o repositório:**
 - git clone https://github.com/Guilherme0035/OpenFeing---Spotify-API.git

2. **Entrar na pasta:**
 - cd spotifyAPI

3. **Compile a aplicação:**
 - mvn spring-boot:run


## Como Testar os Endpoints

1. **Via Swagger:**
 - Acesse a documentação interativa do Swagger em [Swagger UI](http://localhost:8080/swagger-ui.html) para testar os endpoints da API.

2. **Via Postman ou outra ferramenta de sua preferência:**
- Configure os endpoints e envie requisições para os URLs listados na seção de endpoints principais.
