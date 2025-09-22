# 📋 Instruções para Importar no IntelliJ IDEA

## 🚀 Como Importar o Projeto

1. **Abra o IntelliJ IDEA**

2. **Importe o projeto:**
   - Clique em `File` → `Open` ou `Import Project`
   - Navegue até o arquivo `task-manager-api.zip` e selecione-o
   - Ou extraia o ZIP e selecione a pasta `task-manager-api`

3. **Configure o projeto:**
   - O IntelliJ detectará automaticamente que é um projeto Maven
   - Aguarde o download das dependências (pode levar alguns minutos)
   - Certifique-se de que o JDK 11 está configurado

## ⚙️ Configuração do JDK

1. **Vá em:** `File` → `Project Structure` → `Project`
2. **Configure:**
   - Project SDK: Java 11
   - Project language level: 11

## 🏃‍♂️ Como Executar

### Opção 1: Via IntelliJ
1. Localize a classe `TaskManagerApiApplication.java`
2. Clique com botão direito → `Run 'TaskManagerApiApplication'`

### Opção 2: Via Terminal (dentro do IntelliJ)
```bash
mvn spring-boot:run
```

### Opção 3: Compilar e executar JAR
```bash
mvn clean package
java -jar target/task-manager-api-0.0.1-SNAPSHOT.jar
```

## 🔗 URLs Importantes

Após iniciar a aplicação:

- **API Base:** http://localhost:8080
- **Swagger UI:** http://localhost:8080/swagger-ui.html
- **H2 Console:** http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:mem:testdb`
  - Username: `sa`
  - Password: `password`

## 🧪 Executar Testes

```bash
mvn test
```

## 📁 Estrutura do Projeto

```
task-manager-api/
├── src/main/java/com/ipaas/taskmanager/
│   ├── controller/     # Controladores REST
│   ├── service/        # Lógica de negócio
│   ├── repository/     # Repositórios JPA
│   ├── model/          # Entidades
│   ├── dto/            # DTOs
│   ├── exception/      # Tratamento de exceções
│   └── config/         # Configurações
├── src/main/resources/
│   └── application.yml # Configurações da aplicação
├── src/test/           # Testes unitários e de integração
├── pom.xml             # Dependências Maven
└── README.md           # Documentação completa
```

## 🎯 Funcionalidades Implementadas

✅ **Usuários:** Criar e buscar usuários  
✅ **Tarefas:** CRUD completo com filtros e paginação  
✅ **Subtarefas:** Sistema completo (funcionalidade bônus)  
✅ **Validações:** Bean Validation em todos os endpoints  
✅ **Documentação:** Swagger/OpenAPI integrado  
✅ **Testes:** Unitários e de integração  
✅ **Tratamento de Erros:** Exceções personalizadas  

## 🔧 Troubleshooting

### Problema: Dependências não baixam
**Solução:** Clique em `Maven` → `Reload project` ou execute `mvn clean install`

### Problema: JDK não encontrado
**Solução:** Configure o JDK 11 em `File` → `Project Structure` → `SDKs`

### Problema: Porta 8080 ocupada
**Solução:** Altere a porta em `application.yml`:
```yaml
server:
  port: 8081
```

## 📞 Suporte

Consulte o arquivo `README.md` para documentação completa da API e exemplos de uso.

---

**Projeto pronto para desenvolvimento e avaliação! 🚀**

