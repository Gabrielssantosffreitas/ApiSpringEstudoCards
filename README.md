# CardEstudo

Projeto composto por um back-end em Spring Boot e um front-end simples em HTML/CSS/JS para gerenciamento de cartões de estudo (cards) e usuários.

## Estrutura do Projeto

- `SpringBootEstudo/`: Back-end em Java (Spring Boot)
- `front-end/`: Front-end estático (HTML, CSS, JS)

---

## Back-end (Spring Boot)

### Estrutura de Pacotes

- `controller/`: Controladores REST (rotas/endereços da API)
- `entity/`: Entidades JPA (modelos de dados)
  - `card/`: Entidade de cartão de estudo
  - `usuario/`: Entidade de usuário
- `repository/`: Repositórios JPA (acesso ao banco de dados)
- `service/`: Lógica de negócio

### Principais Entidades

- **CardEntity**: Representa um cartão de estudo (provavelmente com campos como id, pergunta, resposta, etc).
- **UsuarioEntity**: Representa um usuário do sistema.

### Rotas (Controllers)

#### CardController

Responsável pelas rotas relacionadas aos cartões de estudo. As rotas típicas em um CRUD seriam:

- `GET /cards` — Lista todos os cartões.
- `GET /cards/{id}` — Busca um cartão pelo ID.
- `POST /cards` — Cria um novo cartão.
- `PUT /cards/{id}` — Atualiza um cartão existente.
- `DELETE /cards/{id}` — Remove um cartão.

#### UsuarioController

Responsável pelas rotas relacionadas aos usuários. Rotas comuns:

- `GET /usuarios` — Lista todos os usuários.
- `GET /usuarios/{id}` — Busca um usuário pelo ID.
- `POST /usuarios` — Cria um novo usuário.
- `PUT /usuarios/{id}` — Atualiza um usuário existente.
- `DELETE /usuarios/{id}` — Remove um usuário.

> Observação: Os nomes exatos das rotas podem variar conforme as anotações nos controllers, mas este é o padrão em projetos Spring Boot REST.

### Outras Informações

- **Persistência**: Utiliza Spring Data JPA para persistência dos dados.
- **Configuração**: O arquivo `application.properties` define configurações do banco de dados e do servidor.
- **Padrão de Projeto**: Segue o padrão MVC (Model-View-Controller).

---

## Front-end

- `cards.html`: Página principal para interação com os cartões.
- `cards.js`: Lógica de interação com a API e manipulação do DOM.
- `style.css`: Estilos da interface.

O front-end provavelmente consome as rotas do back-end para exibir, criar, editar e remover cartões de estudo.

---

## Como Executar

1. **Back-end**: 
   - Navegue até `SpringBootEstudo/` e execute o projeto com Maven (`./mvnw spring-boot:run` ou `mvnw.cmd spring-boot:run` no Windows).
2. **Front-end**: 
   - Abra `front-end/cards.html` em um navegador.

---

Se quiser detalhes de implementação de cada rota ou exemplos de payloads, consulte os controllers ou peça mais detalhes.
