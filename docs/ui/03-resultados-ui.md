# Resultados dos Testes - UI Testing - Sauce Demo


| ID | Cenário | Status | Evidência | Bug vinculado | Observações |
|---|---|---|---|---|---|
| CT-UI-001 | Login com standard_user | Passou | evidencias/ui/login/CT-UI-001-login-standard-user.png | - | - |
| CT-UI-002 | Login com locked_out_user | Passou | evidencias/ui/login/CT-UI-002-login-locked-out-user.png | - | - |
| CT-UI-003 | Login com senha inválida | Passou | evidencias/ui/login/CT-UI-003-login-senha-invalida.png | - | - |
| CT-UI-004 | Login com problem_user | Falhou | evidencias/ui/login/CT-UI-004-login-problem-user.png | BUG-UI-003 | Login realizado, mas todos os produtos exibiram a mesma imagem. |
| CT-UI-005 | Login com performance_glitch_user | Passou | evidencias/ui/login/CT-UI-005-login-performance-glitch-user.png | - | - |
| CT-UI-006 | Abrir menu lateral | Passou | evidencias/ui/logout/CT-UI-006-menu-lateral-aberto.png | - | - |
| CT-UI-007 | Navegar para detalhe de produto | Passou | evidencias/ui/produtos/CT-UI-007-detalhe-produto.png | - | - |
| CT-UI-008 | Ordenar A-Z | Passou | evidencias/ui/produtos/CT-UI-008-ordenacao-nome-a-z.png | - | - |
| CT-UI-009 | Ordenar Z-A | Passou | evidencias/ui/produtos/CT-UI-009-ordenacao-nome-z-a.png | - | - |
| CT-UI-010 | Ordenar menor preço | Passou | evidencias/ui/produtos/CT-UI-010-ordenacao-preco-menor-maior.png | - | - |
| CT-UI-011 | Ordenar maior preço | Passou | evidencias/ui/produtos/CT-UI-011-ordenacao-preco-maior-menor.png | - | - |
| CT-UI-012 | Adicionar item ao carrinho | Passou | evidencias/ui/carrinho/CT-UI-012-adicionar-item-carrinho.png | - | - |
| CT-UI-013 | Remover item pela listagem | Passou | evidencias/ui/carrinho/CT-UI-013-remover-item-listagem.png | - | - |
| CT-UI-014 | Remover item pelo carrinho | Passou | evidencias/ui/carrinho/CT-UI-014-remover-item-carrinho.png | - | - |
| CT-UI-015 | Fluxo completo de compra | Passou | evidencias/ui/checkout/CT-UI-015-checkout-finalizado-sucesso.png | - | - |
| CT-UI-016 | Checkout sem First Name | Falhou | evidencias/ui/checkout/CT-UI-016-checkout-sem-first-name.png | BUG-UI-001 | Bloqueio funcionou, mas todos os campos foram marcados como inválidos. |
| CT-UI-017 | Checkout sem Last Name | Falhou | evidencias/ui/checkout/CT-UI-017-checkout-sem-last-name.png | BUG-UI-001 | Bloqueio funcionou, mas todos os campos foram marcados como inválidos. |
| CT-UI-018 | Checkout sem Postal Code | Falhou | evidencias/ui/checkout/CT-UI-018-checkout-sem-postal-code.png | BUG-UI-001 | Bloqueio funcionou, mas todos os campos foram marcados como inválidos. |
| CT-UI-019 | Cancelar checkout | Passou | evidencias/ui/checkout/CT-UI-019-cancelar-checkout.png | - | - |
| CT-UI-020 | Logout | Passou | evidencias/ui/logout/CT-UI-020-logout-realizado.png | - | - |
| CT-UI-021 | Responsividade mobile | Passou | evidencias/ui/responsividade/CT-UI-021-responsividade-mobile-375x667.webm | - | - |
| CT-UI-022 | Responsividade tablet | Passou | evidencias/ui/responsividade/CT-UI-022-responsividade-tablet-768x1024.png | - | - |
| CT-UI-023 | Navegação por teclado | Falhou | evidencias/ui/acessibilidade/CT-UI-023-navegacao-teclado.png | BUG-UI-002 | Foco visual não é apresentado de forma clara. |
| CT-UI-024 | Análise Lighthouse | Passou | evidencias/ui/acessibilidade/CT-UI-024-lighthouse.png | Passou | Pontuação acima de 90, porém foi observada oportunidade de melhoria relacionada ao foco visual. |

## Resumo

| Métrica | Quantidade |
|---|---:|
| Total de casos | 24 |
| Passou | 19 |
| Falhou | 5 |
| Bloqueado | 0 |
| Pendente | 0 |


