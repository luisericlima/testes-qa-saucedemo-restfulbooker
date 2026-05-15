# Testes Manuais - Sauce Demo e Restful-Booker

Projeto de testes manuais estruturado para validação funcional, exploratória, visual, de acessibilidade, responsividade, segurança e performance de duas aplicações:

- **UI Testing:** Sauce Demo
- **API Testing:** Restful-Booker

O repositório contém documentação em Markdown, collection Postman em JSON, environment do Postman, evidências da execução e registros de bugs encontrados.

---

## 1. Objetivo

Validar os principais fluxos da plataforma Sauce Demo e da API Restful-Booker, assegurando que as funcionalidades essenciais estejam operando conforme o esperado e identificando possíveis falhas funcionais, visuais, de usabilidade, acessibilidade, responsividade, segurança e tratamento de erros.

### UI Testing - Sauce Demo

Foram avaliados os seguintes fluxos:

- Login com diferentes tipos de usuários
- Ordenação e filtragem de produtos
- Visualização de detalhes de produto
- Adição e remoção de itens do carrinho
- Fluxo completo de checkout
- Validação de campos obrigatórios no checkout
- Cancelamento de checkout
- Navegação entre páginas
- Logout
- Responsividade em mobile e tablet
- Acessibilidade com navegação por teclado e Lighthouse

### API Testing - Restful-Booker

Foram avaliados os seguintes fluxos:

- Health check da API
- Autenticação
- CRUD de reservas
- Consulta de reserva por ID
- Filtros de busca
- Validação de campos obrigatórios
- Validação de regras de negócio
- Testes de segurança básica sem token
- Teste simples de performance com Postman Collection Runner
- Collection com scripts de validação

---

## 2. Ferramentas utilizadas

| Ferramenta | Finalidade |
|---|---|
| Google Chrome | Execução dos testes manuais de UI |
| Chrome DevTools | Responsividade, inspeção visual, acessibilidade e análise de performance |
| Lighthouse | Apoio na análise de acessibilidade |
| Postman | Execução dos cenários de API |
| Postman Collection Runner | Execução repetida dos requests para teste simples de performance |
| Markdown | Documentação dos planos, cenários, resultados e bugs |
| GitHub | Versionamento e publicação deste projeto |

---

## 3. URLs utilizadas

| Aplicação | URL |
|---|---|
| Sauce Demo | https://www.saucedemo.com/ |
| Restful-Booker | https://restful-booker.herokuapp.com/ |
| Documentação Restful-Booker | https://restful-booker.herokuapp.com/apidoc/index.html |

---

## 4. Credenciais e dados de teste

### Sauce Demo

Senha padrão utilizada nos testes:

```text
secret_sauce
```

Usuários utilizados:

```text
standard_user
locked_out_user
problem_user
performance_glitch_user
```

Usuários disponíveis, mas não utilizados na execução final:

```text
error_user
visual_user
```

### Restful-Booker

Credenciais utilizadas para autenticação:

```json
{
  "username": "admin",
  "password": "password123"
}
```

Payload base utilizado para criação de reserva:

```json
{
  "firstname": "Luis",
  "lastname": "QA",
  "totalprice": 250,
  "depositpaid": true,
  "bookingdates": {
    "checkin": "2026-06-01",
    "checkout": "2026-06-05"
  },
  "additionalneeds": "Testcheckin"
}
```

---

## 5. Estrutura do projeto

```text
qa-tests-saucedemo-restfulbooker/
├── README.md
├── qa-automation-restfulbooker
│    ├── .gitignore
│    ├── pom.xml
│    ├── README.md
│    └── src/
│         └── test/
│          ├── java/
│          │      └── com/restfulbooker/
│          │           ├── BaseTest.java
│          │           ├── AuthenticationTest.java
│          │           ├── BookingCRUDTest.java
│          │           ├── BookingFilterTest.java
│          │           ├── PerformanceTest.java
│          │           ├── SecurityTest.java
│          │           └── utils/
│          │                └── PayloadReader.java
│          └── resources/
│               └── massas/
│                    ├── autenticacao/
│                    ├── reserva/
│                    ├── performance/
│                    └── seguranca/
├── qa-automation-sauce-demo
│    ├── cypress/
│    ├── e2e/
│    │    ├── accessibility/
│    │    │    └── accessibility.cy.js
│    │    ├── auth/
│    │    │    └── login.cy.js
│    │    ├── cart/
│    │    │    └── shopping-cart.cy.js
│    │    ├── checkout/
│    │    │    └── checkout-flow.cy.js
│    │    ├── navigation/
│    │    │    └── navigation.cy.js
│    │    ├── products/
│    │    │    └── sorting.cy.js
│    │    └── responsive/
│    │        └── responsive.cy.js
│    ├── support/
│    │    ├── commands.js
│    │    ├── e2e.js
│    │    └── index.js
│    ├── cypress.config.js
│    ├── package.json
│    ├── package-lock.json
│    ├── .gitignore
│    └── README.md
├── docs/
│   ├── ui/
│   │   ├── 01-plano-de-testes-ui.md
│   │   ├── 02-cenarios-ui.md
│   │   ├── 03-resultados-ui.md
│   │   ├── 04-riscos-e-melhorias-ui.md
│   │   └── 05-mapa-de-evidencias-ui.md
│   └── api/
│       ├── 01-plano-de-testes-api.md
│       ├── 02-cenarios-api.md
│       ├── 03-resultados-api.md
│       ├── 04-variaveis-de-ambiente.md
│       ├── 05-riscos-e-melhorias-api.md
│       └── 06-mapa-de-evidencias-api.md
├── postman/
│   ├── Restful-Booker - Test.postman_collection.json
│   └── Restful Booker - Test.postman_environment.json
├── evidencias/
│   ├── ui/
│   └── api/
└── bugs/
    ├── BUG-API-001.md
    ├── BUG-API-002.md
    ├── BUG-API-003.md
    ├── BUG-UI-001.md
    ├── BUG-UI-002.md
    └── BUG-UI-003.md
```

---

## 6. Como consultar os testes de UI

1. Acesse o plano de testes:
   - `docs/ui/01-plano-de-testes-ui.md`
2. Consulte os cenários executados:
   - `docs/ui/02-cenarios-ui.md`
3. Consulte a matriz de resultados:
   - `docs/ui/03-resultados-ui.md`
4. Consulte riscos e melhorias:
   - `docs/ui/04-riscos-e-melhorias-ui.md`
5. Consulte o mapa de evidências:
   - `docs/ui/05-mapa-de-evidencias-ui.md`
6. Consulte os bugs encontrados:
   - `bugs/BUG-UI-001.md`
   - `bugs/BUG-UI-002.md`
   - `bugs/BUG-UI-003.md`

---

## 7. Como consultar os testes de API

1. Acesse o plano de testes:
   - `docs/api/01-plano-de-testes-api.md`
2. Consulte os cenários executados:
   - `docs/api/02-cenarios-api.md`
3. Consulte a matriz de resultados:
   - `docs/api/03-resultados-api.md`
4. Consulte as variáveis de ambiente:
   - `docs/api/04-variaveis-de-ambiente.md`
5. Consulte riscos e melhorias:
   - `docs/api/05-riscos-e-melhorias-api.md`
6. Consulte o mapa de evidências:
   - `docs/api/06-mapa-de-evidencias-api.md`
7. Consulte os bugs encontrados:
   - `bugs/BUG-API-001.md`
   - `bugs/BUG-API-002.md`
   - `bugs/BUG-API-003.md`

---

## 8. Como executar novamente os testes de UI

1. Acesse `https://www.saucedemo.com/`.
2. Abra o arquivo `docs/ui/02-cenarios-ui.md`.
3. Execute os cenários seguindo o formato BDD: **Dado, Quando e Então**.
4. Salve as evidências nos caminhos indicados em cada cenário.
5. Atualize a matriz `docs/ui/03-resultados-ui.md`.
6. Caso encontre novo comportamento incorreto, registre um novo bug na pasta `bugs/`.

---

## 9. Como executar novamente os testes de API

1. Abra o Postman.
2. Importe a collection:
   - `postman/Restful-Booker - Test.postman_collection.json`
3. Importe o environment:
   - `postman/Restful Booker - Test.postman_environment.json`
4. Selecione o environment:
   - `Restful Booker - Test`
5. Execute primeiro o request de autenticação:
   - `AUTH - Criar token`
6. Execute os requests principais de Booking na ordem:
   - Health check
   - Auth
   - Listar reservas
   - Criar reserva
   - Buscar reserva criada
   - Atualizar reserva completa
   - Atualizar reserva parcial
   - Deletar reserva
   - Validar reserva deletada
   - Validações negativas
   - Segurança
   - Performance simples
7. Atualize a matriz `docs/api/03-resultados-api.md`.
8. Salve as evidências nos caminhos conforme número do cenário

---

## 10. Padrão de escrita dos cenários

Os cenários de UI e API foram estruturados em formato BDD:

- **Dado:** contexto, massa de dados ou pré-condição do cenário
- **Quando:** ação executada pelo usuário ou pela requisição
- **Então:** resultado esperado

Arquivos principais:

- UI: `docs/ui/02-cenarios-ui.md`
- API: `docs/api/02-cenarios-api.md`

---

## 11. Organização das evidências

Mapas de evidência:

- UI: `docs/ui/05-mapa-de-evidencias-ui.md`
- API: `docs/api/06-mapa-de-evidencias-api.md`

As evidências foram organizadas por funcionalidade:

```text
evidencias/
├── ui/
│   ├── login/
│   ├── produtos/
│   ├── carrinho/
│   ├── checkout/
│   ├── logout/
│   ├── responsividade/
│   └── acessibilidade/
└── api/
    ├── auth/
    ├── booking/
    ├── validacoes/
    ├── seguranca/
    └── performance/
```

---

## 12. Resumo da execução

### UI Testing - Sauce Demo

| Métrica | Quantidade |
|---|---:|
| Total de cenários | 24 |
| Passou | 19 |
| Falhou | 5 |
| Bloqueado | 0 |
| Pendente | 0 |

### API Testing - Restful-Booker

| Métrica | Quantidade |
|---|---:|
| Total de cenários | 19 |
| Passou | 14 |
| Falhou | 5 |
| Bloqueado | 0 |
| Pendente | 0 |

### Resumo geral

| Métrica | Quantidade |
|---|---:|
| Total de cenários executados | 43 |
| Total de cenários aprovados | 33 |
| Total de cenários com falha | 10 |
| Total de bugs documentados | 6 |

---

## 13. Bugs documentados

### Bugs de UI

| ID | Título | Casos relacionados |
|---|---|---|
| BUG-UI-001 | Checkout marca todos os campos como inválidos quando apenas um campo obrigatório está ausente | CT-UI-016, CT-UI-017, CT-UI-018 |
| BUG-UI-002 | Problemas de acessibilidade na página de login | CT-UI-023 |
| BUG-UI-003 | Produtos exibem a mesma imagem após login com `problem_user` | CT-UI-004 |

### Bugs de API

| ID | Título | Casos relacionados |
|---|---|---|
| BUG-API-001 | API retorna `500 Internal Server Error` ao receber payload com campos obrigatórios ausentes | CT-API-011, CT-API-012, CT-API-013 |
| BUG-API-002 | API permite criar reserva com `checkout` anterior ao `checkin` | CT-API-014 |
| BUG-API-003 | Filtro de reservas por datas não retorna reserva existente | CT-API-016 |

---

## 14. Principais observações

### UI

- O login com `standard_user` funcionou corretamente.
- O usuário `locked_out_user` apresentou bloqueio esperado.
- O usuário `problem_user` permitiu login, mas exibiu a mesma imagem para todos os produtos.
- O usuário `performance_glitch_user` permitiu login, mas apresentou lentidão perceptível de aproximadamente 5 segundos.
- O checkout impediu corretamente o avanço quando campos obrigatórios estavam ausentes, mas marcou visualmente todos os campos como inválidos.
- A navegação por teclado apresentou problema de foco visual.
- A análise do Lighthouse apresentou pontuação alta de acessibilidade, mas indicou ausência de ponto de referência principal (foco visual).

### API

- Os fluxos principais de autenticação, criação, consulta, atualização completa e exclusão de reserva funcionaram.
- A atualização parcial com PATCH foi executada com sucesso, retornando status `200` e preservando os campos não enviados no payload.
- A criação de reserva sem campos obrigatórios retornou `500 Internal Server Error`, indicando ausência de tratamento adequado de validação.
- A API permitiu criar reserva com `checkout` anterior ao `checkin`.
- O filtro por datas retornou lista vazia mesmo após criação de reserva compatível.
- Os testes de segurança sem token retornaram `403`, comportamento esperado.
- O teste simples de performance via Collection Runner foi executado com sucesso.

---

## 15. Premissas assumidas

- A API Restful-Booker é um ambiente público e pode ter dados resetados periodicamente.
- Os IDs de reserva são dinâmicos e devem ser gerados durante a execução.
- A collection Postman possui scripts auxiliares para validação de status code e armazenamento de variáveis.
- Os testes foram realizados de forma manual, com evidências salvas em imagem e/ou gravação.
- Alguns usuários Sauce Demo possuem comportamentos específicos e foram utilizados para testes exploratórios.

---

## 16. Critério de conclusão

A execução foi considerada concluída, porque:

- Todos os cenários planejados foram executados.
- As evidências foram registradas e organizadas por funcionalidade.
- Os resultados foram documentados nas matrizes de UI e API.
- Os bugs encontrados foram registrados individualmente.
- A collection e o environment do Postman foram incluídos no projeto.
- Os riscos, melhorias e observações foram documentados.

---

## Automação de testes

Este repositório também contém testes automatizados.

---

### Automação UI - Sauce Demo

Localização:

```bash
qa-automation-sauce-demo/
```

Tecnologias utilizadas:

- Cypress
- JavaScript
- Node.js

#### Pré-requisitos

- Node.js instalado
- npm instalado

#### Como executar

Acesse a pasta do projeto:

```bash
cd qa-automation-sauce-demo
```

Instale as dependências:

```bash
npm install
```

Execute os testes em modo headless:

```bash
npm run cypress:run
```

Ou abra o Cypress em modo interativo:

```bash
npm run cypress:open
```

#### Cobertura automatizada UI

Os testes automatizados de UI tem uma cobertura de cenários dos escopos abaixo:

- Login
- Navegação
- Produtos
- Carrinho
- Checkout
- Logout
- Responsividade
- Verificações básicas de acessibilidade

---

### Automação API - Restful-Booker

Localização:

```bash
qa-automation-restfulbooker/
```

Tecnologias utilizadas:

- Java
- Maven
- JUnit
- RestAssured

#### Pré-requisitos

- Java instalado
- Maven instalado

#### Como executar

Acesse a pasta do projeto:

```bash
cd qa-automation-restfulbooker
```

Execute os testes:

```bash
mvn test
```

#### Cobertura automatizada API

Os testes automatizados de API tem uma cobertura de cenários dos escopos abaixo:

- Autenticação
- Criação de reserva
- Consulta de reserva
- Atualização total de reserva
- Atualização parcial de reserva
- Exclusão de reserva
- Filtros
- Validações negativas
- Testes básicos de segurança
- Verificações simples de tempo de resposta

---
