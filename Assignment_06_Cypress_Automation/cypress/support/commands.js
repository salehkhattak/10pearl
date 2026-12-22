// ***********************************************
// Assignment No. 6 — Custom Cypress Commands
// Reusable commands for login, navigation, and UI interactions
// ***********************************************

import LoginPage from '../pages/LoginPage';
import InventoryPage from '../pages/InventoryPage';
import ProductPage from '../pages/ProductPage';

/**
 * Locate any element by its data-test attribute.
 */
Cypress.Commands.add('getByTestId', (testId) => {
  return cy.get(`[data-test="${testId}"]`);
});

/**
 * Reusable command to clear and type text into a visible input field.
 */
Cypress.Commands.add('typeText', (selector, value, options = {}) => {
  cy.get(selector).should('be.visible').clear();
  if (value !== '' && value !== null && value !== undefined) {
    cy.get(selector).type(value, options);
  }
});

/**
 * Reusable command to click a visible and enabled UI element.
 */
Cypress.Commands.add('clickElement', (selector) => {
  cy.get(selector).should('be.visible').click();
});

/**
 * Reusable Login Command accepting any username and password combination.
 */
Cypress.Commands.add('login', (username, password) => {
  LoginPage.visit();
  LoginPage.login(username, password);
});

/**
 * Quick login shortcut using standard_user credentials from fixtures/users.json.
 */
Cypress.Commands.add('loginAsStandardUser', () => {
  cy.fixture('users').then(({ standardUser }) => {
    cy.login(standardUser.username, standardUser.password);
    InventoryPage.verifyOnHomepage();
  });
});

/**
 * Reusable Logout Command via the burger navigation menu.
 */
Cypress.Commands.add('logoutFromSauceDemo', () => {
  InventoryPage.logout();
  LoginPage.verifyLoginPageLoaded();
});

/**
 * Reusable Product Navigation Command: opens a product detail page by exact product title.
 */
Cypress.Commands.add('navigateToProduct', (productName) => {
  InventoryPage.openProductByName(productName);
  ProductPage.verifyOnProductDetailsPage();
});

/**
 * Reusable Add-to-Cart Command from the inventory catalog.
 */
Cypress.Commands.add('addProductToCartByName', (productName) => {
  InventoryPage.addProductToCart(productName);
});

/**
 * Reusable Sort Command for inventory catalog ('az', 'za', 'lohi', 'hilo').
 */
Cypress.Commands.add('sortProductsBy', (sortOptionValue) => {
  InventoryPage.selectSortOption(sortOptionValue);
});
