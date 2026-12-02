# 🏦 E-Bank AI – Intelligent Banking Microservices Platform

**E-Bank AI** is an intelligent digital banking platform built with **Spring Boot, Spring Cloud, Spring AI, and Microservices Architecture**. The application provides banking management capabilities through REST APIs, GraphQL, and AI-powered conversational interactions.

The platform integrates an AI banking assistant powered by **Groq LLM** and **Model Context Protocol (MCP)**, allowing users to interact with banking services using natural language through Discord.

---

## 🚀 Project Overview

E-Bank AI is designed to demonstrate the implementation of a modern, distributed banking application based on microservices architecture.

The system separates banking responsibilities into independent services, making the platform modular, scalable, maintainable, and easier to extend.

The AI assistant can interact with customer and account management services through MCP tools, enabling users to perform banking-related operations using natural language.

### Key Features

- **Customer Management:** Create, retrieve, update, and search customers.
- **Account Management:** Create and manage bank accounts.
- **Bank Transactions:** Perform deposits (credit) and withdrawals (debit).
- **Balance Management:** Validate balances and prevent negative transactions.
- **Transaction History:** Store account transaction records.
- **REST API:** Expose banking operations through REST endpoints.
- **GraphQL API:** Provide flexible customer data queries and mutations.
- **AI Banking Assistant:** Interact with banking services using natural language.
- **MCP Integration:** Expose banking operations as AI-accessible tools.
- **Discord Integration:** Communicate with the AI banking assistant directly through Discord.
- **Service Discovery:** Dynamically discover microservices through Spring Cloud.

---

## 🏗️ Architecture

The application follows a distributed microservices architecture.

### Architecture Components

| Service | Description | Port |
|---|---|------|
| Gateway Service | API Gateway and dynamic routing | 8899 |
| Account Service | Bank account and transaction management | 8082 |
| Customer Service | Customer management | 8083 |
| E-Bank AI Agent | AI-powered banking assistant | 8085 |
| E-Bank AI Server | MCP server for banking operations | 8082 |
| Customer MCP Server | MCP integration for customer operations | 8083 |

*Note: The ports of Account Service and Customer Service HTTP applications should be confirmed from their respective configurations.*

### Architecture Diagram

```mermaid
flowchart TD
    U[Users] --> D[Discord Bot]
    U --> G[API Gateway :8899]

    D --> AI[E-Bank AI Agent :8085]
    AI --> L[Groq LLM]
    AI --> MCP1[Account MCP Server :8082]
    AI --> MCP2[Customer MCP Server :8083]

    G --> AS[Account Service]
    G --> CS[Customer Service]

    MCP1 --> AS
    MCP2 --> CS

    AS --> DB1[(Account Database)]
    CS --> DB2[(Customer Database)]
```

---

## 🛠️ Technology Stack

### Backend Development
- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Cloud Gateway
- Spring Cloud Discovery
- Spring GraphQL

### Artificial Intelligence
- Spring AI
- Groq API
- OpenAI-compatible Chat API
- GPT-OSS 120B
- Model Context Protocol (MCP)

### Communication & Integration
- REST APIs
- GraphQL
- Discord API
- Java Discord API (JDA)
- Streamable HTTP MCP

### Database & Persistence
- Spring Data JPA
- Hibernate
- Relational Database (depending on service configuration)

### Development Tools
- Maven
- Git
- GitHub
- IntelliJ IDEA
- Postman

---

## 📂 Project Structure

The project is organized into independent Spring Boot services.

```text
ebank-ai/
│
├── gateway-service/
│   └── src/
│
├── account-service/
│   └── src/
│
├── customer-service/
│   └── src/
│
├── ebank-ai-server/
│   └── src/
│
├── ebank-ai-agent/
│   └── src/
│       └── main/
│           ├── java/
│           │   └── com/msbackendappbook/ebankaiagent/
│           │       ├── agents/
│           │       │   └── EbankAIAgent.java
│           │       └── discord/
│           │           └── EbankDiscordController.java
│           │
│           └── resources/
│               └── application.properties
│
└── README.md
```

*The directory structure is illustrative and should be adjusted to match the actual repository.*

---

## 🤖 AI Banking Assistant

The AI assistant is implemented using Spring AI and Groq.

It uses a ChatClient configured with MCP tools, allowing the language model to interact with banking services.

### How It Works

1. A user sends a message through Discord.
2. The Discord controller receives the message.
3. The message is forwarded to the E-Bank AI Agent.
4. The AI agent processes the request using Groq.
5. The AI accesses available MCP tools when necessary.
6. The corresponding microservice executes the requested operation.
7. The AI generates a natural-language response.
8. The response is returned to Discord.

### AI Agent Implementation

```java
@Component
public class EbankAIAgent {

    private final ChatClient chatClient;

    public EbankAIAgent(
            ChatClient.Builder chatClient,
            ToolCallbackProvider tools) {

        this.chatClient = chatClient
                .defaultTools(tools)
                .build();
    }

    public String chat(String query) {
        return chatClient.prompt()
                .user(query)
                .call()
                .content();
    }
}
```

### Supported AI Interactions

Examples of possible natural-language requests:

- Create a new bank account.
- Retrieve an account using its ID.
- Display all bank accounts.
- Find all accounts belonging to a customer.
- Deposit money into an account.
- Withdraw money from an account.
- Register a new customer.
- Search for a customer by email.
- Update customer information.

The actual available operations depend on the MCP tools exposed by the connected services.

---

## 🔌 Model Context Protocol (MCP)

The platform uses **Model Context Protocol (MCP)** to connect the AI agent with banking microservices.

MCP allows the AI assistant to discover and invoke tools exposed by external services.

### Account MCP Tools

| Tool | Description |
|---|---|
| `saveNewAccount` | Create a new bank account |
| `getAccountById` | Retrieve an account by ID |
| `getAllAccount` | Retrieve all accounts |
| `getAccountsByCustomerId` | Retrieve customer accounts |
| `creditAccount` | Deposit money into an account |
| `debitAccount` | Withdraw money from an account |

### Customer MCP Tools

| Tool | Description |
|---|---|
| `saveNewCustomer` | Register a new customer |
| `getCustomerById` | Retrieve a customer by ID |
| `getAll` | Retrieve all customers |
| `findByEmail` | Find a customer by email |
| `updateCustomer` | Update customer information |

### MCP Configuration

```properties
spring.ai.mcp.client.streamable-http.connections.ebank-ai-server.url=http://localhost:8082/mcp

spring.ai.mcp.client.streamable-http.connections.customer-server.url=http://localhost:8083/mcp
```

---

## 🌐 API Documentation

### Account REST API

Base path: `/ebank`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/ebank/save` | Create an account |
| GET | `/ebank/{id}` | Retrieve an account |
| GET | `/ebank` | Retrieve all accounts |
| GET | `/ebank/accounts/{customerId}` | Retrieve customer accounts |
| POST | `/ebank/credit` | Credit an account |
| POST | `/ebank/debit` | Debit an account |

### Customer REST API

Base path: `/customer`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/customer` | Create a customer |
| GET | `/customer/{id}` | Retrieve a customer |
| GET | `/customer` | Retrieve all customers |
| GET | `/customer/email` | Find a customer by email |
| PUT | `/customer/update/{id}` | Update customer information |

### Customer GraphQL API

The Customer Service also provides GraphQL operations.

**Queries:**

```graphql
query {
    getAllCustomers {
        id
        firstName
        lastName
        email
        phone
    }
}
```

```graphql
query {
    getCustomerById(id: 1) {
        id
        firstName
        lastName
        email
    }
}
```

**Mutation:**

```graphql
mutation {
    saveNewCustomer(
        customerDTO: {
            firstName: "Ababacar"
            lastName: "GADIAGA"
            email: "ababacar.gadiaga@example.com"
            phone: "+221770000000"
        }
    ) {
        id
        firstName
        lastName
        email
    }
}
```

*The GraphQL fields must match the actual schema and DTO definitions.*

---

## ⚙️ Installation and Configuration

### Prerequisites

Make sure the following tools are installed:

- Java 21 or compatible project Java version.
- Maven 3.9+
- Git
- An IDE such as IntelliJ IDEA.
- A Groq API key.
- A Discord Bot Token.

### 1. Clone the Repository

```bash
git clone https://github.com/ababacarvan/e-bank-AI-agent.git

cd e-bank-AI-agent
```

### 2. Configure Environment Variables

Create the required environment variables:

```env
GROQ_API_KEY=your_groq_api_key
DISCORD_KEY=your_discord_bot_token
```

Never commit API keys, bot tokens, passwords, or other sensitive credentials to GitHub.

### 3. Configure the AI Agent

Update `application.properties`:

```properties
spring.application.name=ebank-ai-agent

spring.cloud.discovery.enabled=true
spring.cloud.config.enabled=false

server.port=8085

spring.ai.mcp.client.streamable-http.connections.ebank-ai-server.url=http://localhost:8082/mcp

spring.ai.mcp.client.streamable-http.connections.customer-server.url=http://localhost:8083/mcp

spring.ai.openai.base-url=https://api.groq.com/openai/v1

spring.ai.openai.api-key=${GROQ_API_KEY}

spring.ai.openai.chat.options.model=openai/gpt-oss-120b

spring.ai.openai.chat.replay-reasoning-content=false

discord.token=${DISCORD_KEY}
```

### 4. Build the Project

From each service directory, run:

```bash
mvn clean install
```

### 5. Start the Microservices

Start the services in the following logical order:

1. Service Discovery, if configured.
2. Account Service and its MCP server.
3. Customer Service and its MCP server.
4. Gateway Service.
5. E-Bank AI Agent.

Run each Spring Boot application using:

```bash
mvn spring-boot:run
```

Ensure that all configured MCP endpoints are accessible before starting the AI agent.

---

## 💬 Discord Integration

The platform integrates a Discord bot to provide a conversational interface.

Users can send natural-language messages to the bot and receive responses generated by the AI banking assistant.

### Example Conversation

```text
User:
Create a new bank account for customer 1
with an initial balance of 50000.

AI Assistant:
I can help you create a new bank account.
I will use the available banking tools
to process your request.
```

*The example illustrates the intended interaction and is not a guarantee of successful execution without valid data and available MCP services.*

---

## 🔐 Security Considerations

Security is essential for financial applications.

The following practices are recommended:

- Store API keys and Discord tokens in environment variables.
- Never expose sensitive credentials in source code.
- Implement authentication and authorization.
- Secure communication between microservices.
- Validate all incoming requests.
- Protect financial transactions against invalid amounts.
- Apply role-based access control.
- Maintain transaction audit logs.
- Add rate limiting to public APIs.
- Require explicit confirmation for sensitive financial operations initiated through AI.

---

## 🧪 Testing

The application can be tested using:

- Postman for REST API testing.
- GraphQL Playground for GraphQL queries and mutations.
- Discord for AI assistant interactions.
- JUnit and Mockito for unit testing.
- Spring Boot Test for integration testing.

---

## 🚧 Future Improvements

Potential improvements include:

- JWT-based authentication and authorization.
- API Gateway security filters.
- Docker and Docker Compose deployment.
- Kubernetes orchestration.
- Centralized configuration management.
- Distributed tracing and monitoring.
- Kafka-based asynchronous transaction processing.
- Redis caching.
- Comprehensive automated testing.
- Improved transaction history and reporting.
- AI-powered financial summaries.
- Human confirmation workflows for sensitive banking operations.

---

## 👨‍💻 Author

**Ababacar GADIAGA**

Full Stack Developer | Java & Spring Boot | React & Next.js

- **GitHub:** https://github.com/ababacarvan/
- **LinkedIn:** https://www.linkedin.com/in/ababacar-gadiaga-b06781222/

---


---

