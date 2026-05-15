describe('CT-005: Navegação', () => {
  beforeEach(() => {
    cy.fazerLoginComoUsuarioPadrao();
  });

  it('CT-005.1: Abrir menu lateral', () => {
    cy.get('#react-burger-menu-btn').click();
    cy.get('.bm-menu').should('be.visible');
  });

  it('CT-005.2: Fechar menu lateral', () => {
    cy.get('#react-burger-menu-btn').click();
    cy.get('#react-burger-cross-btn').click();
    cy.get('.bm-menu').should('not.be.visible');
  });

  it('CT-005.3: Navegar pela opção All Items', () => {
    cy.get('#react-burger-menu-btn').click();
    cy.get('#inventory_sidebar_link').click();
    cy.url().should('include', '/inventory');
  });

  it('CT-005.4: Validar menu funcional', () => {
    cy.get('#react-burger-menu-btn').click();
    cy.get('.bm-menu').should('be.visible');
    cy.get('#inventory_sidebar_link').should('exist');
  });

  it('CT-005.5: Resetar estado da aplicação', () => {
    cy.adicionarProdutoAoCarrinho('sauce-labs-backpack');
    cy.get('#react-burger-menu-btn').click();
    cy.get('#reset_sidebar_link').click();
    cy.validarBadgeCarrinho(0);
  });

  it('CT-005.6: Voltar à página inicial', () => {
    cy.adicionarProdutoAoCarrinho('sauce-labs-backpack');
    cy.acessarCarrinho();
    cy.visit('/');
    cy.url().should('include', '/');
  });

  it('CT-005.7: Acessar detalhe do produto', () => {
    cy.get('.inventory_item_name').first().click();
    cy.url().should('include', '/inventory-item');
  });

  it('CT-005.8: Voltar do detalhe', () => {
    cy.get('.inventory_item_name').first().click();
    cy.get('[data-test="back-to-products"]').click();
    cy.url().should('include', '/inventory');
  });

  it('CT-005.9: Acessar carrinho', () => {
    cy.get('a[data-test="shopping-cart-link"]').click();
    cy.url().should('include', '/cart');
  });

  it('CT-005.10: Menu visível em mobile', () => {
    cy.viewport(375, 667);
    cy.get('#react-burger-menu-btn').should('be.visible');
  });
});
