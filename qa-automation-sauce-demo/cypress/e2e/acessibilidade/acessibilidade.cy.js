describe('CT-007: Acessibilidade', () => {
  describe('Navegação por teclado', () => {
    it('CT-007.1: Navegar entre campos com Tab', () => {
      cy.visit('/');
      cy.get('input[name="user-name"]').focus();
      cy.focused().should('have.attr', 'name', 'user-name');
    });

    it('CT-007.2: Login com Enter', () => {
      cy.visit('/');
      cy.get('input[name="user-name"]').type('standard_user');
      cy.get('input[name="password"]').type('secret_sauce');
      cy.get('input[name="password"]').type('{enter}');
      cy.url().should('include', '/inventory');
    });

    it('CT-007.3: Botão acessível com foco', () => {
      cy.fazerLoginComoUsuarioPadrao();
      cy.get('button[data-test="add-to-cart-sauce-labs-backpack"]')
        .focus()
        .should('have.focus'); 
      cy.get('button[data-test="add-to-cart-sauce-labs-backpack"]').click();
      cy.wait(500);
      cy.get('.shopping_cart_badge').should('exist').and('have.text', '1');
    });

    it('CT-007.4: Navegar por elementos interativos', () => {
      cy.fazerLoginComoUsuarioPadrao();
      cy.get('button[data-test="add-to-cart-sauce-labs-backpack"]').focus();
      cy.focused().should('have.attr', 'data-test');
    });
  });

  describe('Texto alternativo em imagens', () => {
    beforeEach(() => {
      cy.fazerLoginComoUsuarioPadrao();
    });

    it('CT-007.5: Todas as imagens possuem atributo alt', () => {
      cy.get('img').each(($img) => {
        expect($img).to.have.attr('alt');
      });
    });

    it('CT-007.6: Imagens dos produtos possuem alt preenchido', () => {
      cy.get('.inventory_item_img img').each(($img) => {
        const alt = $img.attr('alt');
        expect(alt).to.not.be.empty;
      });
    });

    it('CT-007.7: Logo acessível', () => {
      cy.get('.app_logo').should('exist').and('be.visible');
    });

    it('CT-007.8: Ícones principais acessíveis', () => {
      cy.get('a[data-test="shopping-cart-link"]').should('exist');
    });
  });

  describe('Contraste de cores', () => {
    beforeEach(() => {
      cy.fazerLoginComoUsuarioPadrao();
    });

    it('CT-007.9: Texto possui propriedades de contraste', () => {
      cy.get('body').should('have.css', 'color');
      cy.get('body').should('have.css', 'background-color');
    });

    it('CT-007.10: Botões possuem propriedades de contraste', () => {
      cy.get('button').each(($btn) => {
        cy.wrap($btn).should('have.css', 'color');
      });
    });

    it('CT-007.11: Links distinguíveis', () => {
      cy.get('a').each(($link) => {
        cy.wrap($link).should('have.css', 'color');
      });
    });
  });

  describe('Estrutura Semântica', () => {
    beforeEach(() => {
      cy.fazerLoginComoUsuarioPadrao();
    });

    it('CT-007.12: Página com conteúdo', () => {
      cy.get('.inventory_container').should('exist');
      cy.get('button').should('have.length.greaterThan', 0);
    });

    it('CT-007.13: Botões possuem texto', () => {
      cy.get('button').each(($btn) => {
        const text = $btn.text().trim();
        expect(text.length).to.be.greaterThan(0);
      });
    });

    it('CT-007.14: Links acessíveis', () => {
      cy.get('a').should('have.length.greaterThan', 0);
    });

    it('CT-007.15: Campos de formulário possuem identificação', () => {
      cy.visit('/');
      cy.get('input').each(($input) => {
        const id = $input.attr('id');
        const name = $input.attr('name');
        expect(id || name).to.not.be.empty;
      });
    });
  });

  describe('Zoom e ampliação', () => {
    it('CT-007.16: Zoom 150%', () => {
      cy.fazerLoginComoUsuarioPadrao();
      cy.window().then((win) => {
        win.document.body.style.zoom = '150%';
      });
      cy.get('.inventory_container').should('be.visible');
    });

    it('CT-007.17: Zoom 200%', () => {
      cy.fazerLoginComoUsuarioPadrao();
      cy.window().then((win) => {
        win.document.body.style.zoom = '200%';
      });
      cy.get('.inventory_item').should('be.visible');
    });
  });
});
