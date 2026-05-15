// Comando para realizar login
Cypress.Commands.add('fazerLogin', (usuario, senha) => {
  cy.get('input[name="user-name"]').clear().type(usuario, { delay: 50 });
  cy.get('input[name="password"]').clear().type(senha, { delay: 50 });
  cy.get('input[type="submit"]').click();
});

// Comando para realizar login com usuário padrão
Cypress.Commands.add('fazerLoginComoUsuarioPadrao', () => {
  cy.visit('/');
  cy.fazerLogin('standard_user', 'secret_sauce');
  cy.url().should('include', '/inventory');
});

// Comando para realizar logout
Cypress.Commands.add('fazerLogout', () => {
  cy.get('#react-burger-menu-btn').click();
  cy.get('#logout_sidebar_link').click();
});

// Comando para adicionar produto ao carrinho
Cypress.Commands.add('adicionarProdutoAoCarrinho', (idProduto) => {
  cy.get(`button[data-test="add-to-cart-${idProduto}"]`).click();
});

// Comando para remover produto do carrinho
Cypress.Commands.add('removerProdutoDoCarrinho', (idProduto) => {
  cy.get(`button[data-test="remove-${idProduto}"]`).click();
});

// Comando para acessar o carrinho
Cypress.Commands.add('acessarCarrinho', () => {
  cy.get('a[data-test="shopping-cart-link"]').click();
});

// Comando para validar carrinho vazio
Cypress.Commands.add('validarCarrinhoVazio', () => {
  cy.get('.cart_item').should('have.length', 0);
});

// Comando para validar o contador do carrinho
Cypress.Commands.add('validarBadgeCarrinho', (quantidade) => {
  if (quantidade === 0) {
    cy.get('.shopping_cart_badge').should('not.exist');
  } else {
    cy.get('.shopping_cart_badge').should('have.text', quantidade);
  }
});
