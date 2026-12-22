package com.tenpearls.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Assignment No. 7 — Task 6: Page Object Model (LoginPage)
 * Encapsulates locators and authentication actions for the SauceDemo Login screen.
 */
public class LoginPage extends BasePage {

    private final By loginLogo = By.cssSelector(".login_logo");
    private final By usernameInput = By.cssSelector("[data-test='username']");
    private final By passwordInput = By.cssSelector("[data-test='password']");
    private final By loginButton = By.cssSelector("[data-test='login-button']");
    private final By errorBanner = By.cssSelector("[data-test='error']");
    private final By errorDismissButton = By.cssSelector("[data-test='error-button'], .error-button");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoginPageDisplayed() {
        return actions.isElementVisibleAfterWait(loginLogo)
                && actions.isElementDisplayed(usernameInput)
                && actions.isElementDisplayed(passwordInput)
                && actions.isElementDisplayed(loginButton);
    }

    public String getLoginLogoText() {
        return actions.getElementText(loginLogo);
    }

    public LoginPage enterUsername(String username) {
        actions.enterText(usernameInput, username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        actions.enterText(passwordInput, password);
        return this;
    }

    public void clickLoginButton() {
        actions.clickElement(loginButton);
    }

    public HomePage loginExpectingSuccess(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
        return new HomePage(driver);
    }

    public LoginPage loginExpectingFailure(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
        return this;
    }

    public boolean isErrorMessageDisplayed() {
        return actions.isElementVisibleAfterWait(errorBanner);
    }

    public String getErrorMessageText() {
        return actions.getElementText(errorBanner);
    }

    public LoginPage dismissErrorMessage() {
        actions.clickElement(errorDismissButton);
        actions.waitForInvisibility(errorBanner);
        return this;
    }

    public boolean isErrorBannerPresentInDom() {
        return actions.isElementDisplayed(errorBanner);
    }
}
