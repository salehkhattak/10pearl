/**
 * Page Object Model: LoginPage
 * Encapsulates SauceDemo Login screen locators, actions, and UI assertions.
 */
class LoginPage {
  elements = {
    loginLogo: () => cy.get('.login_logo'),
    usernameInput: () => cy.get('[data-test="username"]'),
    passwordInput: () => cy.get('[data-test="password"]'),
    loginButton: () => cy.get('[data-test="login-button"]'),
    errorMessageBanner: () => cy.get('[data-test="error"]'),
    errorDismissButton: () => cy.get('[data-test="error-button"], .error-button'),
  };

  visit() {
    cy.visit('/');
    return this;
  }

  verifyLoginPageLoaded() {
    this.elements.loginLogo().should('be.visible').and('have.text', 'Swag Labs');
    this.elements.usernameInput().should('be.visible').and('be.enabled');
    this.elements.passwordInput().should('be.visible').and('be.enabled');
    this.elements.loginButton().should('be.visible').and('have.value', 'Login');
    return this;
  }

  enterUsername(username) {
    this.elements.usernameInput().clear();
    if (username) {
      this.elements.usernameInput().type(username);
    }
    return this;
  }

  enterPassword(password) {
    this.elements.passwordInput().clear();
    if (password) {
      this.elements.passwordInput().type(password, { log: false });
    }
    return this;
  }

  clickLogin() {
    this.elements.loginButton().click();
    return this;
  }

  login(username, password) {
    this.enterUsername(username);
    this.enterPassword(password);
    this.clickLogin();
    return this;
  }

  verifyErrorMessage(expectedText) {
    this.elements
      .errorMessageBanner()
      .should('be.visible')
      .and('contain.text', expectedText);
    return this;
  }

  dismissErrorMessage() {
    this.elements.errorDismissButton().first().click();
    return this;
  }

  verifyErrorNotDisplayed() {
    this.elements.errorMessageBanner().should('not.exist');
    return this;
  }
}

export default new LoginPage();
