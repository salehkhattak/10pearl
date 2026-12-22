/**
 * Assignment No. 6 — Task 2: Automate Login Failure Scenarios
 * Validates negative authentication attempts and error message handling on SauceDemo.
 */

import LoginPage from '../pages/LoginPage';

describe('SauceDemo — Login Failure Scenarios (Negative Authentication)', () => {
  let users;

  before(() => {
    cy.fixture('users').then((data) => {
      users = data;
    });
  });

  beforeEach(() => {
    LoginPage.visit().verifyLoginPageLoaded();
  });

  it('TC-CY-01: Should display credential mismatch error for invalid username and invalid password', () => {
    cy.login(users.invalidUser.username, users.invalidUser.password);
    LoginPage.verifyErrorMessage(users.errorMessages.invalidCredentials);
    cy.url().should('eq', `${Cypress.config('baseUrl')}/`);
  });

  it('TC-CY-02: Should display credential mismatch error for valid username with incorrect password', () => {
    cy.login(users.standardUser.username, users.invalidUser.password);
    LoginPage.verifyErrorMessage(users.errorMessages.invalidCredentials);
  });

  it('TC-CY-03: Should display locked-out error banner when locked_out_user attempts login', () => {
    cy.login(users.lockedOutUser.username, users.lockedOutUser.password);
    LoginPage.verifyErrorMessage(users.errorMessages.lockedOut);
  });

  it('TC-CY-04: Should display required username error when submitting with empty username', () => {
    LoginPage.login('', users.standardUser.password);
    LoginPage.verifyErrorMessage(users.errorMessages.usernameRequired);
  });

  it('TC-CY-05: Should display required password error when submitting with empty password', () => {
    LoginPage.login(users.standardUser.username, '');
    LoginPage.verifyErrorMessage(users.errorMessages.passwordRequired);
  });

  it('TC-CY-06: Should allow dismissing the login error notification banner cleanly', () => {
    cy.login(users.invalidUser.username, users.invalidUser.password);
    LoginPage.verifyErrorMessage(users.errorMessages.invalidCredentials);
    LoginPage.dismissErrorMessage().verifyErrorNotDisplayed();
  });
});
