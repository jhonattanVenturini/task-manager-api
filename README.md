# 🚀 Task Manager API - Desafio Técnico iPaaS

API RESTful para gerenciamento de tarefas internas desenvolvida em Java com Spring Boot.

## 📋 Sobre o Projeto

Esta API permite que usuários criem, atualizem e acompanhem suas tarefas, incluindo funcionalidades avançadas como subtarefas e regras de negócio específicas.

## 🛠️ Tecnologias Utilizadas

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **Spring Validation**
- **H2 Database** (banco em memória)
- **Swagger/OpenAPI 3** (documentação)
- **Maven** (gerenciamento de dependências)
- **JUnit 5** e **Mockito** (testes)

## 🏗️ Arquitetura

O projeto segue uma arquitetura em camadas bem definida:

```
src/main/java/com/ipaas/taskmanager/
├── controller/     # Controladores REST
├── service/        # Lógica de negócio
├── repository/     # Acesso a dados
├── model/          # Entidades JPA
├── dto/            # Objetos de transferência de dados
├── exception/      # Tratamento de exceções
└── config/         # Configurações
```

## 🚀 Como Executar

### Pré-requisitos
- Java 17 ou superior
- Maven 3.6 ou superior

### Executando a aplicação

1. **Clone ou extraia o projeto**
```bash
cd task-manager-api
```

2. **Execute com Maven**
```bash
mvn spring-boot:run
```

3. **Ou compile e execute o JAR**
```bash
mvn clean package
java -jar target/task-manager-api-0.0.1-SNAPSHOT.jar
```

A aplicação estará disponível em: `http://localhost:8080`

## 📚 Documentação da API

### Swagger UI
Acesse a documentação interativa em: `http://localhost:8080/swagger-ui.html`

### Console H2 Database
Acesse o console do banco em: `http://localhost:8080/h2-console`
- **JDBC URL:** `jdbc:h2:mem:testdb`
- **Username:** `sa`
- **Password:** `password`

## 🔗 Endpoints Disponíveis

### 👤 Usuários

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| POST | `/usuarios` | Criar novo usuário |
| GET | `/usuarios/{id}` | Buscar usuário por ID |

### ✅ Tarefas

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| POST | `/tarefas` | Criar nova tarefa |
| GET | `/tarefas?status=PENDENTE` | Listar tarefas por status |
| GET | `/tarefas?status=...&usuarioId=...&page=0&size=10` | Listar com filtros e paginação |
| PATCH | `/tarefas/{id}/status` | Atualizar status da tarefa |

### 📌 Subtarefas (Funcionalidade Bônus)

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| POST | `/tarefas/{tarefaId}/subtarefas` | Criar subtarefa |
| GET | `/tarefas/{tarefaId}/subtarefas` | Listar subtarefas da tarefa |
| PATCH | `/subtarefas/{id}/status` | Atualizar status da subtarefa |

## 📝 Exemplos de Uso

### Criar Usuário
```bash
curl -X POST http://localhost:8080/usuarios \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "João Silva",
    "email": "joao@email.com"
  }'
```

### Criar Tarefa
```bash
curl -X POST http://localhost:8080/tarefas \
  -H "Content-Type: application/json" \
  -d '{
    "titulo": "Implementar API",
    "descricao": "Desenvolver endpoints REST",
    "usuarioId": "uuid-do-usuario"
  }'
```

### Atualizar Status
```bash
curl -X PATCH http://localhost:8080/tarefas/{id}/status \
  -H "Content-Type: application/json" \
  -d '{
    "status": "EM_ANDAMENTO"
  }'
```

## 🎯 Regras de Negócio Implementadas

### Usuário
- Nome e email são obrigatórios
- Email deve ser único e ter formato válido
- ID gerado automaticamente como UUID

### Tarefa
- Título é obrigatório
- Status padrão: `PENDENTE`
- Status possíveis: `PENDENTE`, `EM_ANDAMENTO`, `CONCLUIDA`
- Data de criação gerada automaticamente
- Data de conclusão preenchida apenas quando status = `CONCLUIDA`

### Subtarefa (Bônus)
- Mesmas regras da tarefa
- **Regra especial:** Uma tarefa só pode ser concluída se todas as subtarefas estiverem com status `CONCLUIDA`

## 🧪 Testes

### Executar todos os testes
```bash
mvn test
```

### Cobertura de Testes
- Testes unitários para services
- Testes de integração para controllers
- Testes de validação e exceções
- Teste de contexto da aplicação

## 🔍 Funcionalidades Bônus Implementadas

✅ **Subtarefas** - Sistema completo de subtarefas com regras de negócio  
✅ **Documentação Swagger** - API totalmente documentada  
✅ **Paginação e Filtros** - Busca avançada com múltiplos filtros  
✅ **Testes Abrangentes** - Unitários e de integração  
✅ **Tratamento de Exceções** - Respostas de erro padronizadas  
✅ **Validações Robustas** - Bean Validation em todos os endpoints

## 🏆 Destaques Técnicos

- **Arquitetura Limpa:** Separação clara de responsabilidades
- **Código Limpo:** Seguindo boas práticas e padrões
- **Tratamento de Erros:** Exceções personalizadas e respostas padronizadas
- **Documentação:** README completo e Swagger integrado
- **Testes:** Cobertura abrangente com JUnit e Mockito
- **Configuração:** Pronto para diferentes ambientes

## 📦 Estrutura do Banco de Dados

### Tabelas Criadas Automaticamente
- `usuarios` (id, nome, email)
- `tarefas` (id, titulo, descricao, status, data_criacao, data_conclusao, usuario_id)
- `subtarefas` (id, titulo, descricao, status, data_criacao, data_conclusao, tarefa_id)

## 🤝 Contribuição

Este projeto foi desenvolvido como parte do desafio técnico para a vaga de Desenvolvedor Backend Java na iPaaS.

---

**Desenvolvido com ❤️ usando Java e Spring Boot**

