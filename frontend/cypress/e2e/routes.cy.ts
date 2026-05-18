describe('Public routes', () => {
  beforeEach(() => {
    cy.intercept('GET', '**/api/public/**', { statusCode: 200, body: [] }).as('api');
  });

  const pages: { path: string; text: string }[] = [
    { path: '/', text: 'Build in public' },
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
      cy.contains(p.text);
    });
  });
});
