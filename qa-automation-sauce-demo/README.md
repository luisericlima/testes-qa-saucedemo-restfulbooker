# Automação de Testes Cypress - Sauce Demo

Este projeto contém uma suíte de testes end-to-end desenvolvida com **Cypress** para validar fluxos críticos da aplicação [Sauce Demo](https://www.saucedemo.com). A automação cobre cenários de autenticação, catálogo de produtos, carrinho, checkout, navegação, responsividade e verificações básicas de acessibilidade.

> O objetivo principal é apresentar uma abordagem estruturada de **automação de testes E2E** utilizando Cypress.

## Índice

- [Visão geral](#visão-geral)
- [Tecnologias utilizadas](#tecnologias-utilizadas)
- [Pré-requisitos](#pré-requisitos)
- [Instalação](#instalação)
- [Como executar os testes](#como-executar-os-testes)
- [Estrutura do projeto](#estrutura-do-projeto)
- [Cobertura dos testes](#cobertura-dos-testes)
- [Comandos personalizados](#comandos-personalizados)
- [Configuração do Cypress](#configuração-do-cypress)


## Visão geral

A aplicação automatizada é o **Sauce Demo**, uma plataforma aberta utilizada para demonstração e prática de testes em fluxos de comércio eletrônico. A suíte valida o comportamento esperado da aplicação desde o login até a conclusão da compra, incluindo verificações de layout em diferentes resoluções e validações básicas de acessibilidade.

| Informação | Detalhe |
|---|---|
| Nome do projeto | `qa-automation-sauce-demo` |
| Aplicação testada | Sauce Demo |
| URL base | `https://www.saucedemo.com` |
| Framework de testes | Cypress |
| Tipo de teste | End-to-end, funcional, responsivo e verificações básicas de acessibilidade |
| Total de cenários automatizados | 83 testes |
| Navegador configurado para execução via terminal | Electron |
| Captura de tela em caso de falha | Ativa |

## Tecnologias utilizadas

O projeto utiliza **Node.js** como ambiente de execução e **Cypress 13.6.0** como framework principal de automação.

| Tecnologia | Utilização no projeto |
|---|---|
| Node.js | Ambiente de execução JavaScript |
| npm | Gerenciamento de dependências e scripts |
| Cypress | Automação de testes end-to-end |
| JavaScript | Linguagem utilizada nos testes |
| Electron | Navegador padrão configurado para execução via terminal |

## Pré-requisitos

Antes de executar o projeto, é necessário ter o Node.js instalado.

| Dependência | Recomendação |
|---|---|
| Node.js | Versão LTS recente |
| npm | Instalado junto com o Node.js |
| Git | Opcional, para clonar e versionar o projeto |
| Acesso à internet | Necessário para acessar o Sauce Demo |

## Instalação

Clone o repositório ou extraia o arquivo do projeto para uma pasta local. Em seguida, instale as dependências definidas no `package.json`.

```bash
npm install
```

Esse comando instala o Cypress e as dependências necessárias de acordo com o `package-lock.json`, garantindo uma instalação consistente entre ambientes.

## Como executar os testes

O projeto disponibiliza scripts npm para executar toda a suíte ou subconjuntos específicos por domínio funcional. A execução completa roda em modo headless no navegador Electron.

```bash
npm run cypress:run
```

Para abrir o Cypress em modo interativo, utilize:

```bash
npm run cypress:open
```

| Script | Descrição |
|---|---|
| `npm run cypress:open` | Abre o Cypress em modo interativo |
| `npm run cypress:run` | Executa todos os testes em modo headless com Electron |
| `npm run cypress:run:autenticacao` | Executa apenas os testes de autenticação |
| `npm run cypress:run:produtos` | Executa apenas os testes de produtos e ordenação |
| `npm run cypress:run:carrinho` | Executa apenas os testes do carrinho |
| `npm run cypress:run:checkout` | Executa apenas os testes de checkout |
| `npm run cypress:run:navegacao` | Executa apenas os testes de navegação |
| `npm run cypress:run:responsividade` | Executa apenas os testes de responsividade |
| `npm run cypress:run:acessibilidade` | Executa apenas os testes de acessibilidade |

## Estrutura do projeto

A organização dos arquivos segue uma separação por responsabilidade, mantendo os testes agrupados por funcionalidade e os comandos reutilizáveis centralizados na pasta de suporte.

```text
qa-automation-sauce-demo/
├── cypress/
│   ├── e2e/
│   │   ├── acessibilidade/
│   │   │   └── acessibilidade.cy.js
│   │   ├── auth/
│   │   │   └── login.cy.js
│   │   ├── carrinho/
│   │   │   └── carrinho-compras.cy.js
│   │   ├── checkout/
│   │   │   └── checkout-flow.cy.js
│   │   ├── navegacao/
│   │   │   └── navegacao.cy.js
│   │   ├── produtos/
│   │   │   └── ordenacao.cy.js
│   │   └── responsividade/
│   │       └── responsividade.cy.js
│   └── support/
│       ├── commands.js
│       ├── e2e.js
│       └── index.js
├── cypress.config.js
├── package.json
├── package-lock.json
├── .gitignore
└── README.md
```

| Caminho | Responsabilidade |
|---|---|
| `cypress/e2e/auth` | Cenários de login, logout e acesso protegido |
| `cypress/e2e/produtos` | Validações do inventário, produtos e ordenação |
| `cypress/e2e/carrinho` | Operações de adicionar, remover e validar produtos no carrinho |
| `cypress/e2e/checkout` | Fluxo de checkout, validações obrigatórias e conclusão de compra |
| `cypress/e2e/navegacao` | Menu lateral, detalhe de produto, carrinho e reset da aplicação |
| `cypress/e2e/responsividade` | Validações em resoluções mobile, tablet, desktop e orientação horizontal |
| `cypress/e2e/acessibilidade` | Verificações de foco, texto, imagens, contraste e zoom |
| `cypress/support/commands.js` | Comandos personalizados reutilizados pelos testes |
| `cypress.config.js` | Configuração global do Cypress |

## Cobertura dos testes

A suíte possuí **83 cenários automatizados**, divididos em sete escopos funcionais.

| Código | Área | Arquivo | Quantidade de testes | Principais validações |
|---|---|---|---:|---|
| CT-001 | Autenticação | `auth/login.cy.js` | 10 | Login válido, usuário bloqueado, credenciais inválidas, campos vazios, logout e acesso protegido |
| CT-002 | Produtos e ordenação | `produtos/ordenacao.cy.js` | 10 | Inventário, quantidade de produtos, ordenação A-Z, Z-A, preço e atributos dos produtos |
| CT-003 | Carrinho | `carrinho/carrinho-compras.cy.js` | 12 | Adição, remoção, badge, persistência, carrinho vazio e múltiplos produtos |
| CT-004 | Checkout | `checkout/checkout-flow.cy.js` | 10 | Início do checkout, preenchimento, resumo, conclusão, erros obrigatórios e cancelamento |
| CT-005 | Navegação | `navegacao/navegacao.cy.js` | 10 | Menu lateral, opção All Items, opção Reset App State, detalhe de produto e acesso ao carrinho |
| CT-006 | Responsividade | `responsividade/responsividade.cy.js` | 14 | Mobile, tablet, desktop, orientação da tela e funcionamento dos fluxos em diferentes viewports |
| CT-007 | Acessibilidade | `acessibilidade/acessibilidade.cy.js` | 17 | Foco, Enter no login, atributos `alt`, texto em botões, links, inputs e zoom |

### Autenticação

Os testes de autenticação validam cenários positivos e negativos de login. A suíte confirma que um usuário padrão consegue acessar a página de produtos, que usuários bloqueados recebem erro, que credenciais inválidas são rejeitadas e que o logout redireciona o usuário para a tela inicial de login.

### Produtos e ordenação

A área de produtos verifica a exibição dos produtos, a existência dos seis produtos esperados e as opções de ordenação disponíveis. Também são validados nome, descrição, preço e imagem.

### Carrinho

Os cenários do carrinho cobrem as operações principais de uma experiência de compra: adicionar produtos, remover produtos, validar o contador do carrinho, navegar para a página de carrinho, confirmar quantidades e garantir o comportamento esperado quando o carrinho está vazio.

### Checkout

O fluxo de checkout é testado desde o início do processo até a confirmação final da compra. A suíte também valida os principais campos obrigatórios, garantindo que erros sejam apresentados quando nome, sobrenome ou CEP não são preenchidos.

### Navegação

Os testes de navegação validam menu lateral, acesso à lista de itens, reset do estado da aplicação, detalhe do produto, retorno ao inventário e comportamento do menu em viewport mobile.

### Responsividade

Os testes responsivos utilizam diferentes resoluções para simular experiências no contexto mobile, tablet, desktop e orientação vertical/horizontal.

### Acessibilidade

A suíte possui verificações básicas de acessibilidade, como foco em elementos, envio com Enter, existência de atributos `alt`, presença de texto em botões, distinção de links, estrutura mínima de formulários e comportamento visual com zoom. Essas validações são baseadas em seletores e propriedades do DOM e não substituem uma auditoria completa de acessibilidade.

## Comandos personalizados

O arquivo `cypress/support/commands.js` centraliza comandos reutilizáveis. 

| Comando | Finalidade |
|---|---|
| `cy.fazerLogin(usuario, senha)` | Preenche credenciais e envia o formulário de login |
| `cy.fazerLoginComoUsuarioPadrao()` | Acessa a aplicação e autentica com o usuário padrão |
| `cy.fazerLogout()` | Abre o menu lateral e executa logout |
| `cy.adicionarProdutoAoCarrinho(idProduto)` | Adiciona um produto ao carrinho pelo seu identificador |
| `cy.removerProdutoDoCarrinho(idProduto)` | Remove um produto do carrinho pelo seu identificador |
| `cy.acessarCarrinho()` | Navega para a página do carrinho |
| `cy.validarCarrinhoVazio()` | Valida que o carrinho não contém itens |
| `cy.validarBadgeCarrinho(quantidade)` | Valida o número apresentado no badge do carrinho ou a sua ausência |

## Configuração do Cypress

A configuração principal está em `cypress.config.js`. Esse arquivo define a URL base, dimensões padrão de viewport, tempos de espera e comportamento de captura de evidências.

| Configuração | Valor | Descrição |
|---|---|---|
| `baseUrl` | `https://www.saucedemo.com` | Endereço base da aplicação testada |
| `viewportWidth` | `1280` | Largura padrão do navegador |
| `viewportHeight` | `720` | Altura padrão do navegador |
| `defaultCommandTimeout` | `8000` | Tempo máximo para comandos Cypress |
| `requestTimeout` | `8000` | Tempo máximo da requisição |
| `responseTimeout` | `8000` | Tempo máximo para respostas |
| `pageLoadTimeout` | `30000` | Tempo máximo de carregamento de página |
| `specPattern` | `cypress/e2e/**/*.cy.js` | Padrão dos arquivos de teste |
| `supportFile` | `cypress/support/e2e.js` | Arquivo de suporte carregado antes dos testes |
| `screenshotOnRunFailure` | `true` | Gera capturas de tela quando um teste falha |
| `video` | `false` | Desativa gravação de vídeo |


