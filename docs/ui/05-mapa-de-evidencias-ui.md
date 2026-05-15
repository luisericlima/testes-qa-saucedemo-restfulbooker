# Mapa de Evidências - UI Testing - Sauce Demo

Use este arquivo como checklist para salvar as capturas de tela exatamente na pasta e com o nome indicado.

| Caso | Pasta | Nome do arquivo | O que evidenciar |
|---|---|---|---|
| CT-UI-001 | `evidencias/ui/login/` | `CT-UI-001-login-standard-user.png` | Print da página `/inventory.html` com o título `Products` visível após login. |
| CT-UI-002 | `evidencias/ui/login/` | `CT-UI-002-login-locked-out-user.png` | Print da mensagem de erro de usuário bloqueado. |
| CT-UI-003 | `evidencias/ui/login/` | `CT-UI-003-login-senha-invalida.png` | Print da mensagem de erro para senha inválida. |
| CT-UI-004 | `evidencias/ui/login/` | `CT-UI-004-login-problem-user.png` | Print da tela após login com `problem_user`, destacando inconsistência na exibição das imagens dos produtos. |
| CT-UI-005 | `evidencias/ui/login/` | `CT-UI-005-login-performance-glitch-user.png` | Print da tela de produtos após carregamento e anotação do tempo percebido nas observações. |
| CT-UI-006 | `evidencias/ui/logout/` | `CT-UI-006-menu-lateral-aberto.png` | Print do menu lateral aberto com as opções visíveis. |
| CT-UI-007 | `evidencias/ui/produtos/` | `CT-UI-007-detalhe-produto.png` | Print da página de detalhe do produto com nome, imagem, descrição e preço visíveis. |
| CT-UI-008 | `evidencias/ui/produtos/` | `CT-UI-008-ordenacao-nome-a-z.png` | Print da listagem após selecionar `Name (A to Z)`, mostrando a ordem dos produtos. |
| CT-UI-009 | `evidencias/ui/produtos/` | `CT-UI-009-ordenacao-nome-z-a.png` | Print da listagem após selecionar `Name (Z to A)`, mostrando a ordem dos produtos. |
| CT-UI-010 | `evidencias/ui/produtos/` | `CT-UI-010-ordenacao-preco-menor-maior.png` | Print da listagem após selecionar `Price (low to high)`, mostrando os preços. |
| CT-UI-011 | `evidencias/ui/produtos/` | `CT-UI-011-ordenacao-preco-maior-menor.png` | Print da listagem após selecionar `Price (high to low)`, mostrando os preços. |
| CT-UI-012 | `evidencias/ui/carrinho/` | `CT-UI-012-adicionar-item-carrinho.png` | Print com contador do carrinho exibindo `1` e/ou produto presente no carrinho. |
| CT-UI-013 | `evidencias/ui/carrinho/` | `CT-UI-013-remover-item-listagem.png` | Print após remover o item pela listagem, com contador atualizado/removido. |
| CT-UI-014 | `evidencias/ui/carrinho/` | `CT-UI-014-remover-item-carrinho.png` | Print do carrinho após remoção do item, evidenciando carrinho vazio. |
| CT-UI-015 | `evidencias/ui/checkout/` | `CT-UI-015-checkout-finalizado-sucesso.png` | Print da tela final com a mensagem `Thank you for your order!`. |
| CT-UI-016 | `evidencias/ui/checkout/` | `CT-UI-016-checkout-sem-first-name.png` | Print da mensagem de erro de First Name obrigatório e marcação visual de erro para todos os outros campos mesmo não estando errados. |
| CT-UI-017 | `evidencias/ui/checkout/` | `CT-UI-017-checkout-sem-last-name.png` | Print da mensagem de erro de Last Name obrigatório e marcação visual de erro para todos os outros campos mesmo não estando errados. |
| CT-UI-018 | `evidencias/ui/checkout/` | `CT-UI-018-checkout-sem-postal-code.png` | Print da mensagem de erro de Postal Code obrigatório e marcação visual de erro para todos os outros campos mesmo não estando errados. |
| CT-UI-019 | `evidencias/ui/checkout/` | `CT-UI-019-cancelar-checkout.png` | Print após clicar em `Cancel`, mostrando que a compra não foi finalizada. |
| CT-UI-020 | `evidencias/ui/logout/` | `CT-UI-020-logout-realizado.png` | Print da tela de login após logout. |
| CT-UI-021 | `evidencias/ui/responsividade/` | `CT-UI-021-responsividade-mobile-375x667.png` | Vídeo em modo responsivo mobile 375x667 mostrando o fluxo validado. |
| CT-UI-022 | `evidencias/ui/responsividade/` | `CT-UI-022-responsividade-tablet-768x1024.png` | Print em modo responsivo tablet 768x1024 mostrando o fluxo validado. |
| CT-UI-023 | `evidencias/ui/acessibilidade/` | `CT-UI-023-navegacao-teclado.png` | Print mostrando que não existe foco visível para elemento selecionado . |
| CT-UI-024 | `evidencias/ui/acessibilidade/` | `CT-UI-024-lighthouse.png` | Print do resultado da análise Lighthouse. |
