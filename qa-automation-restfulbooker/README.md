# QA Automation - Restful-Booker

Projeto de automação de testes de API para a aplicação **Restful-Booker**, utilizando **Java**, **JUnit 4**, **Maven** e **RestAssured**.

O projeto está documentado em português e mantém os nomes das classes originais para preservar a estrutura já criada.

## Visão geral

A suíte possui testes para os principais fluxos da API:

- Autenticação
- Criação, consulta, atualização e exclusão de reservas
- Filtros e buscas de reservas
- Validações simples de tempo de resposta
- Validações básicas de segurança

## Estrutura do projeto

```text
qa-automation-restfulbooker/
├── .gitignore
├── pom.xml
├── README.md
└── src/
│    └── test/
│        ├── java/
│        │   └── com/restfulbooker/
│        │       ├── BaseTest.java
│        │       ├── AuthenticationTest.java
│        │       ├── BookingCRUDTest.java
│        │       ├── BookingFilterTest.java
│        │       ├── PerformanceTest.java
│        │       ├── SecurityTest.java
│        │       └── utils/
│        │           └── PayloadReader.java
│        └── resources/
│            └── massas/
│                ├── autenticacao/
│                ├── reserva/
│                ├── performance/
│                └── seguranca/
```

## Massas de teste

Os corpos das requisições estão em arquivos JSON dentro da pasta:

```text
src/test/resources/massas/
```

Exemplos:

```text
massas/autenticacao/admin-valido.json
massas/reserva/criar-padrao.json
massas/reserva/atualizar-completo.json
massas/seguranca/data-invalida.json
```

Nos testes, as massas são carregadas com o método `lerPayload(...)` da classe `PayloadReader`:

```java
private static final String PAYLOAD_RESERVA = lerPayload("reserva/criar-padrao.json");
```

## Classe base

A classe `BaseTest` centraliza as configurações comuns:

- URL base da API
- Content-Type e Accept como `application/json`
- Log do corpo das respostas recebidas
- Autenticação e reaproveitamento do token
- Especificações de requisição padrão e autenticada

## Logs das respostas

O projeto utiliza `ResponseLoggingFilter(LogDetail.BODY)` nas especificações de requisição. Com isso, o `response body` recebido pela API é exibido no console durante a execução dos testes.

## Pré-requisitos

- Java 11 ou superior
- Maven 3.8 ou superior

## Como executar

Instalar dependências e executar todos os testes:

```bash
mvn clean test
```

Executar uma classe específica:

```bash
mvn test -Dtest=AuthenticationTest
mvn test -Dtest=BookingCRUDTest
mvn test -Dtest=BookingFilterTest
mvn test -Dtest=PerformanceTest
mvn test -Dtest=SecurityTest
```

Para executar um teste específico:

```bash
mvn test -Dtest=AuthenticationTest#deveAutenticarComCredenciaisValidas
```

Para gerar relatório Surefire:

```bash
mvn surefire-report:report
```

O relatório será gerado em:

```text
target/site/surefire-report.html
```

## Cobertura

| Categoria | Classe | Objetivo |
|---|---|---|
| Autenticação | `AuthenticationTest` | Validar geração de token e cenários de credenciais inválidas |
| CRUD de reservas | `BookingCRUDTest` | Validar criação, consulta, atualização e exclusão de reservas |
| Filtros | `BookingFilterTest` | Validar filtros por nome, sobrenome e datas |
| Performance | `PerformanceTest` | Validar tempos de resposta em operações principais (básico) |
| Segurança | `SecurityTest` | Validar cenários básicos de segurança, como token inválido, acesso não autorizado e payloads com entradas maliciosas |

## Credenciais utilizadas

| Campo | Valor |
|---|---|
| Usuário | `admin` |
| Senha | `password123` |
| URL base | `https://restful-booker.herokuapp.com` |

## Exemplo de teste

```java
@Test
public void deveCriarReserva() {
    given()
            .spec(obterSpecRequisicao())
            .body(PAYLOAD_RESERVA)
            .when()
            .post("/booking")
            .then()
            .statusCode(200)
            .body("bookingid", notNullValue());
}
```

## Tecnologias

| Tecnologia | Uso |
|---|---|
| Java | Linguagem principal |
| Maven | Gerenciamento de dependências e execução |
| JUnit 4 | Estrutura dos testes |
| RestAssured | Requisições e validações da API |
| Hamcrest | Matchers para asserts |
| JsonPath | Leitura de campos dos JSONs |

