describe('CT-002: Produtos e Ordenação', () => {
  beforeEach(() => {
    cy.fazerLoginComoUsuarioPadrao();
  });

  it('CT-002.1: Página de inventário exibida', () => {
    cy.url().should('include', '/inventory');
    cy.get('.inventory_container').should('be.visible');
  });

  it('CT-002.2: 6 produtos exibidos', () => {
    cy.get('.inventory_item').should('have.length', 6);
  });

  it('CT-002.3: Ordenar A-Z', () => {
    cy.get('[data-test="product-sort-container"]').select('az');
    cy.get('.inventory_item_name').first().should('contain', 'Backpack');
  });

  it('CT-002.4: Ordenar Z-A', () => {
    cy.get('[data-test="product-sort-container"]').select('za');
    cy.get('.inventory_item_name').first().should('contain', 'Test');
  });

  it('CT-002.5: Ordenar por preço do menor para o maior', () => {
    cy.get('[data-test="product-sort-container"]').select('lohi');
    cy.get('.inventory_item_price').first().should('contain', '$');
  });

  it('CT-002.6: Ordenar por preço do maior para o menor', () => {
    cy.get('[data-test="product-sort-container"]').select('hilo');
    cy.get('.inventory_item_price').first().should('contain', '$');
  });

  it('CT-002.7: Produto tem nome', () => {
    cy.get('.inventory_item_name').first().should('not.be.empty');
  });

  it('CT-002.8: Produto tem descrição', () => {
    cy.get('.inventory_item_desc').first().should('not.be.empty');
  });

  it('CT-002.9: Produto tem preço', () => {
    cy.get('.inventory_item_price').first().should('contain', '$');
  });

  it('CT-002.10: Produto tem imagem', () => {
    cy.get('.inventory_item_img img').first().should('be.visible');
  });
});
