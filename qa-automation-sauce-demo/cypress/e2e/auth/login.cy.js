describe('CT-001: Autenticação - Sauce Demo', () => {
  beforeEach(() => {
    cy.visit('/');
  });

  it('CT-001.1: Login com usuário padrão', () => {
    cy.fazerLogin('standard_user', 'secret_sauce');
    cy.url().should('include', '/inventory');
    cy.get('.inventory_container').should('be.visible');
  });

  it('CT-001.2: Login com usuário bloqueado', () => {
    cy.fazerLogin('locked_out_user', 'secret_sauce');
    cy.get('[data-test="error"]').should('contain', 'locked out');
  });

  it('CT-001.3: Login com senha inválida', () => {
    cy.fazerLogin('standard_user', 'wrong_password');
    cy.get('[data-test="error"]').should('be.visible');
  });

  it('CT-001.4: Login com usuário inválido', () => {
    cy.fazerLogin('invalid_user', 'secret_sauce');
    cy.get('[data-test="error"]').should('be.visible');
  });

  it('CT-001.5: Login com campos vazios', () => {
    cy.get('input[type="submit"]').click();
    cy.get('[data-test="error"]').should('be.visible');
  });

  it('CT-001.6: Login com problem_user', () => {
    cy.fazerLogin('problem_user', 'secret_sauce');
    cy.url().should('include', '/inventory');
  });

  it('CT-001.7: Login com performance_glitch_user', () => {
    cy.fazerLogin('performance_glitch_user', 'secret_sauce');
    cy.url().should('include', '/inventory');
  });

  it('CT-001.8: Logout após login', () => {
    cy.fazerLogin('standard_user', 'secret_sauce');
    cy.fazerLogout();
    cy.url().should('include', '/');
  });

  it('CT-001.9: Página de login exibida após logout', () => {
    cy.fazerLogin('standard_user', 'secret_sauce');
    cy.fazerLogout();
    cy.get('input[name="user-name"]').should('be.visible');
  });

  it('CT-001.10: Acesso protegido sem autenticação', () => {
    cy.visit('/inventory', { failOnStatusCode: false });
    cy.url().should('include', '/');
  });
});
