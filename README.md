# TP3 - Sistema CRUD Web REST

### Tecnologias Utilizadas
- Spring Boot 3.5.6
- Spring Data JPA (H2)
- Spring Data MongoDB
- Spring Data Redis
- Spring Web
- Spring Validation
- JUnit 5
- MockMvc

## 🚀 Como Executar

### Executar a Aplicação
mvn spring-boot:run
```
# Executar todos os testes
mvn test

**## 📡 Endpoints Disponíveis**

### Funcionários (JPA + H2)
- `GET /api/funcionarios` - Lista todos os funcionários
- `GET /api/funcionarios/{id}` - Busca funcionário por ID
- `POST /api/funcionarios` - Cria novo funcionário
- `PUT /api/funcionarios/{id}` - Atualiza funcionário
- `DELETE /api/funcionarios/{id}` - Deleta funcionário
- `GET /api/funcionarios/cargo/{cargo}` - Busca por cargo

### Clientes (JPA + H2)
- `GET /api/clientes` - Lista todos os clientes
- `GET /api/clientes/{id}` - Busca cliente por ID
- `POST /api/clientes` - Cria novo cliente
- `PUT /api/clientes/{id}` - Atualiza cliente
- `DELETE /api/clientes/{id}` - Deleta cliente
- `GET /api/clientes/nome/{nome}` - Busca por nome

### Produtos (MongoDB)
- `GET /api/produtos` - Lista todos os produtos
- `GET /api/produtos/{id}` - Busca produto por ID
- `POST /api/produtos` - Cria novo produto
- `PUT /api/produtos/{id}` - Atualiza produto
- `DELETE /api/produtos/{id}` - Deleta produto
- `GET /api/produtos/categoria/{categoria}` - Busca por categoria
- `GET /api/produtos/nome/{nome}` - Busca por nome
- `GET /api/produtos/estoque-baixo/{limite}` - Busca com estoque baixo

### Fornecedores (Redis)
- `GET /api/fornecedores` - Lista todos os fornecedores
- `GET /api/fornecedores/{id}` - Busca fornecedor por ID
- `POST /api/fornecedores` - Cria novo fornecedor
- `PUT /api/fornecedores/{id}` - Atualiza fornecedor
- `DELETE /api/fornecedores/{id}` - Deleta fornecedor

### Projetos (MongoDB)
- `GET /api/projetos` - Lista todos os projetos
- `GET /api/projetos/{id}` - Busca projeto por ID
- `POST /api/projetos` - Cria novo projeto
- `PUT /api/projetos/{id}` - Atualiza projeto
- `DELETE /api/projetos/{id}` - Deleta projeto
- `GET /api/projetos/status/{status}` - Busca por status
- `GET /api/projetos/responsavel/{responsavel}` - Busca por responsável
- `GET /api/projetos/nome/{nome}` - Busca por nome
