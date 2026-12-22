/**
 * Assignment No. 6 — Task 3: Automate Login Success Flow and Homepage Validation
 * Validates standard user authentication, redirection to /inventory.html, and core UI components.
 */

import LoginPage from '../pages/LoginPage';
import InventoryPage from '../pages/InventoryPage';

describe('SauceDemo — Successful Login Flow & Homepage UI Validation', () => {
  let users;

  before(() => {
    cy.fixture('users').then((data) => {
      users = data;
    });
  });

  it('TC-CY-07: Should log in with valid credentials and redirect to the Inventory homepage', () => {
    cy.login(users.standardUser.username, users.standardUser.password);
    InventoryPage.verifyOnHomepage();
  });

  it('TC-CY-08: Should render all primary homepage components (logo, title, cart, sort filter, 6 products, footer)', () => {
    cy.loginAsStandardUser();
    InventoryPage.verifyCoreHomepageUI();
  });

  it('TC-CY-09: Should display all navigation links inside the left burger sidebar menu', () => {
    cy.loginAsStandardUser();
    InventoryPage.verifySidebarNavigationMenu();
  });

  it('TC-CY-10: Should log out cleanly and prevent unauthenticated access to /inventory.html', () => {
    cy.loginAsStandardUser();
    cy.logoutFromSauceDemo();
    cy.visit('/inventory.html', { failOnStatusCode: false });
    LoginPage.verifyErrorMessage(users.errorMessages.unauthorizedAccess);
  });
});
