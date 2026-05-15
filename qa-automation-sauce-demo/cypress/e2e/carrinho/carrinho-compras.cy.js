describe('CT-003: Carrinho', () => {
  beforeEach(() => {
    cy.fazerLoginComoUsuarioPadrao();
  });

  it('CT-003.1: Adicionar um produto', () => {
    cy.adicionarProdutoAoCarrinho('sauce-labs-backpack');
    cy.validarBadgeCarrinho(1);
  });

  it('CT-003.2: Adicionar múltiplos produtos', () => {
    cy.adicionarProdutoAoCarrinho('sauce-labs-backpack');
    cy.adicionarProdutoAoCarrinho('sauce-labs-bike-light');
    cy.validarBadgeCarrinho(2);
  });

  it('CT-003.3: Acessar carrinho', () => {
    cy.adicionarProdutoAoCarrinho('sauce-labs-backpack');
    cy.acessarCarrinho();
    cy.url().should('include', '/cart');
  });

  it('CT-003.4: Validar produto no carrinho', () => {
    cy.adicionarProdutoAoCarrinho('sauce-labs-backpack');
    cy.acessarCarrinho();
    cy.get('.cart_item').should('have.length', 1);
  });

  it('CT-003.5: Remover produto', () => {
    cy.adicionarProdutoAoCarrinho('sauce-labs-backpack');
    cy.acessarCarrinho();
    cy.get('button[data-test="remove-sauce-labs-backpack"]').click();
    cy.get('.cart_item').should('have.length', 0);
  });

  it('CT-003.6: Quantidade de produtos', () => {
    cy.adicionarProdutoAoCarrinho('sauce-labs-backpack');
    cy.adicionarProdutoAoCarrinho('sauce-labs-bike-light');
    cy.acessarCarrinho();
    cy.get('.cart_item').should('have.length', 2);
  });

  it('CT-003.7: Validar preço no carrinho', () => {
    cy.adicionarProdutoAoCarrinho('sauce-labs-backpack');
    cy.acessarCarrinho();
    cy.get('.inventory_item_price').should('contain', '$');
  });

  it('CT-003.8: Continuar comprando', () => {
    cy.adicionarProdutoAoCarrinho('sauce-labs-backpack');
    cy.acessarCarrinho();
    cy.get('[data-test="continue-shopping"]').click();
    cy.url().should('include', '/inventory');
  });

  it('CT-003.9: Carrinho mantém item adicionado', () => {
    cy.adicionarProdutoAoCarrinho('sauce-labs-backpack');
    cy.url().should('include', '/inventory'); 
    cy.validarBadgeCarrinho(1);
  });

  it('CT-003.10: Adicionar e remover múltiplos produtos', () => {
    cy.adicionarProdutoAoCarrinho('sauce-labs-backpack');
    cy.adicionarProdutoAoCarrinho('sauce-labs-bike-light');
    cy.acessarCarrinho();
    cy.get('button[data-test="remove-sauce-labs-backpack"]').click();
    cy.get('.cart_item').should('have.length', 1);
  });

  it('CT-003.11: Carrinho vazio', () => {
    cy.acessarCarrinho();
    cy.get('.cart_item').should('have.length', 0);
  });

  it('CT-003.12: Adicionar todos os produtos', () => {
    cy.get('button[data-test^="add-to-cart"]').each(($btn) => {
      cy.wrap($btn).click();
    });
    cy.validarBadgeCarrinho(6);
  });
});
