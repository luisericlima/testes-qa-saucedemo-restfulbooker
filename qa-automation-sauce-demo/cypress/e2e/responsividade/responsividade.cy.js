describe('CT-006: Responsividade', () => {
  describe('Mobile (375x667)', () => {
    beforeEach(() => {
      cy.viewport(375, 667);
      cy.fazerLoginComoUsuarioPadrao();
    });

    it('CT-006.1: Validar inventário mobile', () => {
      cy.get('.inventory_container').should('be.visible');
    });

    it('CT-006.2: Validar produtos visíveis mobile', () => {
      cy.get('.inventory_item').should('have.length', 6);
    });

    it('CT-006.3: Validar carrinho mobile', () => {
      cy.adicionarProdutoAoCarrinho('sauce-labs-backpack');
      cy.acessarCarrinho();
      cy.url().should('include', '/cart');
    });

    it('CT-006.4: Validar menu mobile', () => {
      cy.get('#react-burger-menu-btn').click();
      cy.get('.bm-menu').should('be.visible');
    });
  });

  describe('Tablet (768x1024)', () => {
    beforeEach(() => {
      cy.viewport(768, 1024);
      cy.fazerLoginComoUsuarioPadrao();
    });

    it('CT-006.5: Validar inventário tablet', () => {
      cy.get('.inventory_container').should('be.visible');
    });

    it('CT-006.6: Validar produtos tablet', () => {
      cy.get('.inventory_item').should('have.length', 6);
    });

    it('CT-006.7: Validar carrinho tablet', () => {
      cy.adicionarProdutoAoCarrinho('sauce-labs-backpack');
      cy.acessarCarrinho();
      cy.url().should('include', '/cart');
    });

    it('CT-006.8: Validar checkout tablet', () => {
      cy.adicionarProdutoAoCarrinho('sauce-labs-backpack');
      cy.acessarCarrinho();
      cy.get('[data-test="checkout"]').click();
      cy.url().should('include', '/checkout-step-one');
    });
  });

  describe('Desktop (1920x1080)', () => {
    beforeEach(() => {
      cy.viewport(1920, 1080);
      cy.fazerLoginComoUsuarioPadrao();
    });

    it('CT-006.9: Validar inventário desktop', () => {
      cy.get('.inventory_container').should('be.visible');
    });

    it('CT-006.10: Validar todos os produtos desktop', () => {
      cy.get('.inventory_item').should('have.length', 6);
    });

    it('CT-006.11: Validar layout desktop', () => {
      cy.get('.inventory_container').should('exist');
    });

    it('CT-006.12: Validar ordenação desktop', () => {
      cy.get('[data-test="product-sort-container"]').select('az');
      cy.get('.inventory_item_name').first().should('contain', 'Backpack');
    });
  });

  describe('Orientação horizontal da tela', () => {
    it('CT-006.13: Validar orientação horizontal mobile', () => {
      cy.viewport(667, 375);
      cy.fazerLoginComoUsuarioPadrao();
      cy.get('.inventory_container').should('be.visible');
    });

    it('CT-006.14: Validar orientação horizontal tablet', () => {
      cy.viewport(1024, 768);
      cy.fazerLoginComoUsuarioPadrao();
      cy.get('.inventory_container').should('be.visible');
    });
  });
});
