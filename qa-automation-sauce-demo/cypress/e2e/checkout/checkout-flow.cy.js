describe('CT-004: Checkout', () => {
  beforeEach(() => {
    cy.fazerLoginComoUsuarioPadrao();
    cy.adicionarProdutoAoCarrinho('sauce-labs-backpack');
    cy.acessarCarrinho();
  });

  it('CT-004.1: Iniciar checkout', () => {
    cy.get('[data-test="checkout"]').click();
    cy.url().should('include', '/checkout-step-one');
  });

  it('CT-004.2: Preencher dados do checkout', () => {
    cy.get('[data-test="checkout"]').click();
    cy.get('[data-test="firstName"]').type('João');
    cy.get('[data-test="lastName"]').type('Silva');
    cy.get('[data-test="postalCode"]').type('12345');
    cy.get('[data-test="continue"]').click();
    cy.url().should('include', '/checkout-step-two');
  });

  it('CT-004.3: Resumo do pedido', () => {
    cy.get('[data-test="checkout"]').click();
    cy.get('[data-test="firstName"]').type('João');
    cy.get('[data-test="lastName"]').type('Silva');
    cy.get('[data-test="postalCode"]').type('12345');
    cy.get('[data-test="continue"]').click();
    cy.get('.cart_item').should('have.length', 1);
  });

  it('CT-004.4: Finalizar pedido', () => {
    cy.get('[data-test="checkout"]').click();
    cy.get('[data-test="firstName"]').type('João');
    cy.get('[data-test="lastName"]').type('Silva');
    cy.get('[data-test="postalCode"]').type('12345');
    cy.get('[data-test="continue"]').click();
    cy.get('[data-test="finish"]').click();
    cy.url().should('include', '/checkout-complete');
  });

  it('CT-004.5: Mensagem de sucesso', () => {
    cy.get('[data-test="checkout"]').click();
    cy.get('[data-test="firstName"]').type('João');
    cy.get('[data-test="lastName"]').type('Silva');
    cy.get('[data-test="postalCode"]').type('12345');
    cy.get('[data-test="continue"]').click();
    cy.get('[data-test="finish"]').click();
    cy.get('.complete-header').should('contain', 'Thank you');
  });

  it('CT-004.6: Checkout sem nome', () => {
    cy.get('[data-test="checkout"]').click();
    cy.get('[data-test="lastName"]').type('Silva');
    cy.get('[data-test="postalCode"]').type('12345');
    cy.get('[data-test="continue"]').click();
    cy.get('[data-test="error"]').should('be.visible');
  });

  it('CT-004.7: Checkout sem sobrenome', () => {
    cy.get('[data-test="checkout"]').click();
    cy.get('[data-test="firstName"]').type('João');
    cy.get('[data-test="postalCode"]').type('12345');
    cy.get('[data-test="continue"]').click();
    cy.get('[data-test="error"]').should('be.visible');
  });

  it('CT-004.8: Checkout sem CEP', () => {
    cy.get('[data-test="checkout"]').click();
    cy.get('[data-test="firstName"]').type('João');
    cy.get('[data-test="lastName"]').type('Silva');
    cy.get('[data-test="continue"]').click();
    cy.get('[data-test="error"]').should('be.visible');
  });

  it('CT-004.9: Cancelar checkout', () => {
    cy.get('[data-test="checkout"]').click();
    cy.get('[data-test="cancel"]').click();
    cy.url().should('include', '/cart');
  });

  it('CT-004.10: Voltar a partir do resumo', () => {
    cy.get('[data-test="checkout"]').click();
    cy.get('[data-test="firstName"]').type('João');
    cy.get('[data-test="lastName"]').type('Silva');
    cy.get('[data-test="postalCode"]').type('12345');
    cy.get('[data-test="continue"]').click();
    cy.get('[data-test="cancel"]').click();
    cy.url().should('include', '/inventory');
  });
});
