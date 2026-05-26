const TERMS_ACCEPTANCE_KEY = 'nfolio_terms_accepted_v1';

describe('Public routes', () => {
  beforeEach(() => {
    cy.intercept('GET', '**/api/public/**', { statusCode: 200, body: [] }).as('api');
    cy.clearLocalStorage();
  });

  it('shows welcome banner until terms are accepted on home', () => {
    cy.visit('/');
    cy.get('[data-testid="welcome-banner"]').should('be.visible');
    cy.get('[data-testid="terms-checkbox"]').check();
    cy.get('[data-testid="terms-accept"]').click();
    cy.get('[data-testid="welcome-banner"]').should('not.exist');
    cy.reload();
    cy.get('[data-testid="welcome-banner"]').should('not.exist');
  });

  it('hides welcome banner when terms were previously accepted', () => {
    cy.visit('/', {
      onBeforeLoad(win) {
        win.localStorage.setItem(TERMS_ACCEPTANCE_KEY, 'true');
      },
    });
    cy.get('[data-testid="welcome-banner"]').should('not.exist');
    cy.contains('Build in public');
  });

  it('does not show welcome banner on non-home routes', () => {
    cy.visit('/projects');
    cy.get('[data-testid="welcome-banner"]').should('not.exist');
    cy.contains('Projects');
  });

  it('keeps continue disabled until the terms checkbox is checked', () => {
    cy.visit('/');
    cy.get('[data-testid="terms-accept"]').should('be.disabled');
    cy.get('[data-testid="terms-checkbox"]').check();
    cy.get('[data-testid="terms-accept"]').should('not.be.disabled');
  });

  it('loads /terms directly', () => {
    cy.visit('/terms');
    cy.contains('h1', 'Terms and Conditions');
    cy.contains('Acceptance');
    cy.contains('Use of the site');
  });

  const pages: { path: string; text: string; acceptTerms?: boolean }[] = [
    { path: '/', text: 'Build in public', acceptTerms: true },
    { path: '/terms', text: 'Terms and Conditions' },
    { path: '/projects', text: 'Projects' },
    { path: '/opensource', text: 'Open source' },
    { path: '/services', text: 'Services' },
    { path: '/tools', text: 'Visitor tools' },
    { path: '/contact', text: 'Contact' },
    { path: '/experience-game', text: 'Gamified résumé' },
    { path: '/admin/login', text: 'Admin login' },
  ];

  pages.forEach((p) => {
    it(`loads ${p.path}`, () => {
      cy.visit(p.path);
      if ('acceptTerms' in p && p.acceptTerms) {
        cy.get('[data-testid="terms-checkbox"]').check();
        cy.get('[data-testid="terms-accept"]').click();
      }
      cy.contains(p.text);
    });
  });

  it('loads terms page from welcome banner link', () => {
    cy.visit('/');
    cy.get('[data-testid="terms-link"]').click();
    cy.contains('Terms and Conditions');
  });

  it('stores terms acceptance in localStorage', () => {
    cy.visit('/');
    cy.get('[data-testid="terms-checkbox"]').check();
    cy.get('[data-testid="terms-accept"]').click();
    cy.window()
      .its('localStorage')
      .invoke('getItem', TERMS_ACCEPTANCE_KEY)
      .should('eq', 'true');
  });

  it('still shows welcome banner after viewing terms without accepting', () => {
    cy.visit('/');
    cy.get('[data-testid="terms-link"]').click();
    cy.contains('Terms and Conditions');
    cy.go('back');
    cy.get('[data-testid="welcome-banner"]').should('be.visible');
  });

  it('does not persist acceptance when continue stays disabled', () => {
    cy.visit('/');
    cy.get('[data-testid="terms-accept"]').should('be.disabled');
    cy.window()
      .its('localStorage')
      .invoke('getItem', TERMS_ACCEPTANCE_KEY)
      .should('be.null');
    cy.get('[data-testid="welcome-banner"]').should('be.visible');
  });
});
