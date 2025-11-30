
# springmvc-andrews

Aplicação Spring Boot (MVC) simples para gerenciamento de tarefas via API REST.

## 🚀 Como rodar localmente

### 1. Abra o terminal e entre na pasta do projeto:
```sh
cd tarefas-springmvc
```

### 2. Compile o projeto:
```sh
mvn clean install
```

### 3. Rode a aplicação:
```sh
mvn spring-boot:run
```

### 4. A API estará disponível em:
```
http://localhost:8080
```

### 5. Console do banco H2:
```
http://localhost:8080/h2-console
```

```

## 📡 Endpoints

| Método | Endpoint | Descrição |
|--------|-----------|------------|
| POST | /tarefas | Criar tarefa |
| GET | /tarefas | Listar tarefas |
| PUT | /tarefas/{id} | Atualizar |
| DELETE | /tarefas/{id} | Remover |

## 🧪 Rodando testes
```sh
mvn test
```
