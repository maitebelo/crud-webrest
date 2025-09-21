# TP3 - Sistema CRUD Web REST

Sistema de gerenciamento empresarial com 5 entidades diferentes usando diferentes tipos de persistência.

## 🏗️ Arquitetura

### Entidades e Persistência
- **Funcionário** - JPA + H2 (dados relacionais)
- **Cliente** - JPA + H2 (dados relacionais)
- **Produto** - MongoDB (dados flexíveis)
- **Fornecedor** - Redis (cache rápido)
- **Projeto** - MongoDB (dados flexíveis)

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

### Pré-requisitos
- Java 17+
- Maven 3.6+
- MongoDB (opcional - pode usar embedded)
- Redis (opcional - pode usar embedded)

### Executando a Aplicação
```bash
# Clone o repositório
git clone <url-do-repositorio>

# Navegue para o diretório
cd crud-webrest

# Execute a aplicação
mvn spring-boot:run
```

### Executando os Testes
```bash
# Executar todos os testes
mvn test

# Executar testes específicos
mvn test -Dtest=FuncionarioControllerTest
```

## 📡 Endpoints Disponíveis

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

## 📊 Códigos de Status HTTP

| Situação | Código | Justificativa |
|----------|--------|---------------|
| Requisição bem-sucedida (GET) | 200 OK | Retorno padrão de sucesso |
| Recurso criado (POST) | 201 CREATED | Confirmação de criação |
| Recurso atualizado (PUT) | 200 OK | Atualização válida |
| Recurso não encontrado | 404 NOT FOUND | Entidade inexistente |
| Requisição inválida | 400 BAD REQUEST | Falha na validação |
| Recurso removido (DELETE) | 204 NO CONTENT | Deleção sem retorno |

## 🧪 Testes

### Tipos de Teste
- **Testes Unitários**: Services com Mockito
- **Testes de Integração**: Controllers com MockMvc
- **Testes de Repositório**: Validação de persistência

### Exemplo de Teste
```java
@Test
void testCriarFuncionario() throws Exception {
    FuncionarioDTO novoFuncionario = new FuncionarioDTO();
    novoFuncionario.setNome("João Silva");
    novoFuncionario.setCargo("Desenvolvedor");
    novoFuncionario.setEmail("joao@empresa.com");
    novoFuncionario.setSalario(5000.0);
    
    mockMvc.perform(post("/api/funcionarios")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(novoFuncionario)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.nome").value("João Silva"));
}
```

## 🔧 Configuração

### application.properties
```properties
# H2 Database
spring.datasource.url=jdbc:h2:mem:empresa
spring.h2.console.enabled=true

# MongoDB
spring.data.mongodb.uri=mongodb://localhost:27017/tp3db

# Redis
spring.redis.host=localhost
spring.redis.port=6379
```

## 📝 Exemplo de Uso

### Criar Funcionário
```bash
curl -X POST http://localhost:8080/api/funcionarios \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "João Silva",
    "cargo": "Desenvolvedor",
    "email": "joao@empresa.com",
    "salario": 5000.0
  }'
```

### Criar Produto
```bash
curl -X POST http://localhost:8080/api/produtos \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "Notebook Dell",
    "descricao": "Notebook para desenvolvimento",
    "preco": 2500.0,
    "estoque": 10,
    "categoria": "Informática"
  }'
```

## 🎯 Funcionalidades Implementadas

✅ CRUD completo para 5 entidades  
✅ Validação de dados com Bean Validation  
✅ Códigos de status HTTP apropriados  
✅ Diferentes tipos de persistência  
✅ Testes unitários e de integração  
✅ Documentação completa  
✅ Tratamento de erros  
✅ CORS habilitado  

## 📁 Estrutura do Projeto

```
src/
├── main/java/com/example/crud_webrest/
│   ├── controller/     # Controllers REST
│   ├── model/         # Entidades
│   ├── repository/    # Repositórios
│   ├── service/       # Services
│   ├── dto/          # DTOs
│   └── config/       # Configurações
└── test/java/com/example/crud_webrest/
    ├── controller/    # Testes de integração
    └── service/       # Testes unitários
```
