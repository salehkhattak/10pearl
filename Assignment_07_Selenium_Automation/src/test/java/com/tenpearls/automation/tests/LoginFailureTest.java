package com.tenpearls.automation.tests;

import com.tenpearls.automation.base.BaseTest;
import com.tenpearls.automation.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Assignment No. 7 — Task 2: Automate Login Failure Scenarios
 * Verifies negative login attempts and validates application error banners using TestNG assertions.
 */
public class LoginFailureTest extends BaseTest {

    private static final String ERROR_INVALID_CREDENTIALS =
            "Epic sadface: Username and password do not match any user in this service";
    private static final String ERROR_LOCKED_OUT =
            "Epic sadface: Sorry, this user has been locked out.";
    private static final String ERROR_USERNAME_REQUIRED =
            "Epic sadface: Username is required";
    private static final String ERROR_PASSWORD_REQUIRED =
            "Epic sadface: Password is required";

    @Test(priority = 1, description = "TC-SEL-01: Verify error message when both username and password are invalid")
    public void testInvalidUsernameAndInvalidPassword() {
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page should load properly.");

        loginPage.loginExpectingFailure(
                ConfigReader.get("invalid.username"),
                ConfigReader.get("invalid.password")
        );

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error banner must be visible for invalid login.");
        Assert.assertEquals(
                loginPage.getErrorMessageText(),
                ERROR_INVALID_CREDENTIALS,
                "Mismatch in invalid credentials error message."
        );
        Assert.assertFalse(
                loginPage.getCurrentUrl().contains("/inventory.html"),
                "User must remain on Login screen upon authentication failure."
        );
    }

    @Test(priority = 2, description = "TC-SEL-02: Verify error message when valid username is submitted with wrong password")
    public void testValidUsernameWithIncorrectPassword() {
        loginPage.loginExpectingFailure(
                ConfigReader.get("standard.username"),
                ConfigReader.get("invalid.password")
        );

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error banner must appear for wrong password.");
        Assert.assertEquals(loginPage.getErrorMessageText(), ERROR_INVALID_CREDENTIALS);
    }

    @Test(priority = 3, description = "TC-SEL-03: Verify locked_out_user account displays locked-out error banner")
    public void testLockedOutUserLoginAttempt() {
        loginPage.loginExpectingFailure(
                ConfigReader.get("locked.username"),
                ConfigReader.get("standard.password")
        );

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Locked-out banner should be displayed.");
        Assert.assertEquals(loginPage.getErrorMessageText(), ERROR_LOCKED_OUT);
    }

    @Test(priority = 4, description = "TC-SEL-04: Verify submitting empty username displays required-field validation error")
    public void testEmptyUsernameLoginAttempt() {
        loginPage.loginExpectingFailure("", ConfigReader.get("standard.password"));

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Empty username error banner should be displayed.");
        Assert.assertEquals(loginPage.getErrorMessageText(), ERROR_USERNAME_REQUIRED);
    }

    @Test(priority = 5, description = "TC-SEL-05: Verify submitting empty password displays required-field validation error")
    public void testEmptyPasswordLoginAttempt() {
        loginPage.loginExpectingFailure(ConfigReader.get("standard.username"), "");

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Empty password error banner should be displayed.");
        Assert.assertEquals(loginPage.getErrorMessageText(), ERROR_PASSWORD_REQUIRED);
    }

    @Test(priority = 6, description = "TC-SEL-06: Verify dismissing login error notification removes error banner from DOM")
    public void testDismissLoginErrorMessageBanner() {
        loginPage.loginExpectingFailure(
                ConfigReader.get("invalid.username"),
                ConfigReader.get("invalid.password")
        );
        Assert.assertTrue(loginPage.isErrorMessageDisplayed());

        loginPage.dismissErrorMessage();
        Assert.assertFalse(loginPage.isErrorBannerPresentInDom(), "Error banner should be removed after dismissal.");
    }
}
