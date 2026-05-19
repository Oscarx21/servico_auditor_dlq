# Serviço Auditor DLQ

Microsserviço em Java 17 + Spring Boot 3.5 que consome mensagens de uma Dead Letter Queue (DLQ) no AWS SQS e as persiste em banco de dados para auditoria e análise posterior.

Quando uma mensagem falha no processamento e é movida para a DLQ, este serviço a captura automaticamente, calcula sua severidade com base no volume de itens do pedido e a armazena com status `PENDING_ANALYSIS` para que a equipe técnica possa investigar.

---

## Por que Arquitetura Hexagonal?

A arquitetura hexagonal (Ports and Adapters) foi escolhida por adequação ao contexto do serviço e às boas práticas de desenvolvimento de microsserviços.

**Isolamento do domínio** — as regras de negócio ficam na camada `domain`, sem qualquer dependência de Spring, JPA ou AWS. Isso garante que a lógica principal possa ser testada de forma isolada, sem precisar subir banco de dados ou conexão com a nuvem.

**Flexibilidade tecnológica** — toda comunicação com tecnologias externas ocorre através de interfaces (portas). Se o SQS precisar ser substituído por Kafka, ou o H2 por PostgreSQL, basta criar um novo adaptador — o domínio e os casos de uso não são tocados.

**Responsabilidades bem definidas** — cada peça tem um papel claro:
- `DlqConsumer` recebe as mensagens da fila (adaptador de entrada)
- `AuditService` executa a regra de negócio (caso de uso)
- `AuditErrorRepositoryAdapter` persiste os dados no banco (adaptador de saída)

**Testabilidade** — com as portas definidas como interfaces, é simples criar mocks para testes unitários sem depender de infraestrutura real.

**Responsabilidade única** — por ser um microsserviço com foco exclusivo em auditoria de erros, a arquitetura hexagonal se encaixa perfeitamente: uma porta de entrada (SQS) e uma porta de saída (banco de dados), resultando em uma estrutura enxuta e fácil de evoluir.

---

## Estrutura do Projeto

```
├── application
│   ├── port/in   → SaveAuditErrorUseCase     # Contrato do caso de uso
│   ├── port/out  → AuditErrorRepositoryPort  # Contrato de persistência
│   └── service   → AuditService              # Orquestra domínio e portas
├── domain
│   ├── model     → AuditError                # Modelo de domínio puro
│   └── enums     → Severity, Status          # Enums do domínio
└── infrastructure
    ├── adapter/in  → DlqConsumer                    # Consome mensagens do SQS
    ├── adapter/out → AuditErrorEntity               # Entidade JPA
    │               → AuditErrorJpaRepository        # Repositório Spring Data
    │               → AuditErrorRepositoryAdapter    # Implementa a porta de saída
    ├── dto         → OrderEventDTO, OrderItemDTO     # DTOs da mensagem recebida
    └── util        → SeverityCalculator             # Cálculo de severidade
```

---

## Fluxo de Processamento

```
AWS SQS (DLQ)
      ↓
DlqConsumer           → deserializa o payload JSON
      ↓
AuditService          → calcula severidade e monta o modelo de domínio
      ↓
AuditErrorRepositoryAdapter → converte para entidade JPA e persiste
      ↓
Banco de Dados (H2)
```

---

## Cálculo de Severidade

A severidade é calculada com base no total de itens do pedido que gerou o erro:

| Total de Itens | Severidade |
|----------------|------------|
| Acima de 100   | HIGH       |
| Entre 50 e 100 | MEDIUM     |
| Abaixo de 50   | LOW        |

---

## Tecnologias Utilizadas

| Tecnologia       | Finalidade                       |
|------------------|----------------------------------|
| Java 17          | Linguagem principal              |
| Spring Boot 3.5  | Framework base                   |
| Spring Cloud AWS | Integração com AWS SQS           |
| Spring Data JPA  | Persistência de dados            |
| H2 Database      | Banco de dados em memória        |
| Lombok           | Redução de boilerplate           |
| Jackson          | Deserialização de mensagens JSON |

---

## Como Executar

Configure as credenciais AWS (necessário para conectar ao SQS):

```powershell
$env:AWS_ACCESS_KEY_ID="sua_access_key"
$env:AWS_SECRET_ACCESS_KEY="sua_secret_key"
$env:AWS_SESSION_TOKEN="seu_session_token"
```

Execute a aplicação:

```bash
mvn spring-boot:run
```

Acesse o H2 Console para visualizar os registros auditados:

```
URL:      http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:auditoria
User:     sa
Password: (vazio)
```

---

## Autor

Oscar Coradi Neto
