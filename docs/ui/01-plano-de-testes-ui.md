# Plano de Testes - UI Testing - Sauce Demo

## 1. Objetivo

Validar os principais fluxos da plataforma Sauce Demo, assegurando que as funcionalidades essenciais estejam funcionando conforme o esperado e identificando possíveis falhas funcionais, visuais, de usabilidade, responsividade e acessibilidade.

## 2. Escopo

- Autenticação com diferentes usuários
- Listagem de produtos
- Ordenação de produtos
- Detalhes de produto
- Inclusão e remoção de itens no carrinho
- Checkout completo
- Cancelamento de checkout
- Navegação entre páginas
- Logout
- Responsividade 
- Acessibilidade

### Fora de escopo (Não realizados)

- Validação de integrações de pagamento
- Validação de banco de dados


## 3. Ambiente

| Item | Valor |
|---|---|
| Aplicação | Sauce Demo |
| URL | https://www.saucedemo.com/ |
| Navegador | Chrome |
| Sistema operacional | Windows 11 |
| Data da execução | 13/05/2026 |
| Responsável | Luis Eric |

## 4. Dados de teste

| Usuário | Senha | Objetivo |
|---|---|---|
| standard_user | secret_sauce | Fluxos positivos principais |
| locked_out_user | secret_sauce | Validação de usuário bloqueado |
| problem_user | secret_sauce | Identificar inconsistências funcionais/visuais |
| performance_glitch_user | secret_sauce | Avaliar lentidão/performance percebida |
| error_user | secret_sauce | Explorar erros funcionais |
| visual_user | secret_sauce | Explorar inconsistências visuais |

## 5. Estratégia de testes

Os testes foram executados seguindo casos de teste documentados, com registro de:

- Resultado esperado
- Resultado obtido
- Status: Passou ou Falhou 
- Evidência
- Observações
- Bug vinculado, quando existir

## 6. Necessários para execução

- Aplicação Sauce Demo acessível
- Navegador funcional de preferência Chrome
- Credenciais disponíveis na página inicial

## 7. Critérios de saída

- Todos os cenários obrigatórios executados
- Evidências salvas
- Bugs documentados
- Riscos e melhorias documentados
- Resultados documentados



