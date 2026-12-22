package com.tenpearls.automation.tests;

import com.tenpearls.automation.base.BaseTest;
import com.tenpearls.automation.pages.HomePage;
import com.tenpearls.automation.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

/**
 * Assignment No. 7 — Task 3: Automate Login Success Flow and Homepage Validation
 * Verifies valid user login, homepage redirection, navigation sidebar links, and dashboard UI elements.
 */
public class LoginSuccessAndHomepageTest extends BaseTest {

    @Test(priority = 1, description = "TC-SEL-07: Verify valid login redirects standard_user to Homepage (/inventory.html)")
    public void testSuccessfulLoginRedirectsToHomepage() {
        HomePage homePage = loginPage.loginExpectingSuccess(
                ConfigReader.get("standard.username"),
                ConfigReader.get("standard.password")
        );

        Assert.assertTrue(homePage.isOnHomePage(), "User should be redirected to /inventory.html homepage.");
        Assert.assertTrue(homePage.getCurrentUrl().endsWith("/inventory.html"), "URL should end with /inventory.html.");
        Assert.assertEquals(homePage.getPageHeaderText(), "Products", "Homepage title should equal 'Products'.");
    }

    @Test(priority = 2, description = "TC-SEL-08: Validate primary homepage UI elements (logo, cart, sort dropdown, product grid, footer)")
    public void testHomepagePrimaryUiComponents() {
        HomePage homePage = loginPage.loginExpectingSuccess(
                ConfigReader.get("standard.username"),
                ConfigReader.get("standard.password")
        );

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(homePage.isOnHomePage(), "Homepage should be loaded.");
        softAssert.assertEquals(homePage.getAppLogoText(), "Swag Labs", "Header brand logo mismatch.");
        softAssert.assertEquals(homePage.getPageHeaderText(), "Products", "Section title mismatch.");
        softAssert.assertTrue(homePage.isBurgerMenuButtonDisplayed(), "Burger navigation menu icon should be visible.");
        softAssert.assertTrue(homePage.isShoppingCartIconDisplayed(), "Shopping cart icon should be visible.");
        softAssert.assertTrue(homePage.isSortDropdownDisplayed(), "Product sort filter dropdown should be visible.");
        softAssert.assertEquals(homePage.getDisplayedProductCount(), 6, "Homepage should display 6 catalog products.");
        softAssert.assertTrue(homePage.isFooterDisplayed(), "Application footer should be visible.");
        softAssert.assertAll();
    }

    @Test(priority = 3, description = "TC-SEL-09: Validate navigation menu links and active user session controls")
    public void testNavigationSidebarMenuItems() {
        HomePage homePage = loginPage.loginExpectingSuccess(
                ConfigReader.get("standard.username"),
                ConfigReader.get("standard.password")
        );

        homePage.openNavigationMenu();
        Assert.assertTrue(
                homePage.areNavigationMenuItemsVisible(),
                "All 4 navigation sidebar links (All Items, About, Logout, Reset App State) must be visible."
        );
        Assert.assertEquals(
                homePage.getAboutSidebarHref(),
                "https://saucelabs.com/",
                "About navigation link should target https://saucelabs.com/."
        );
        homePage.closeNavigationMenu();
    }

    @Test(priority = 4, description = "TC-SEL-10: Verify user logout returns to Login screen and restricts unauthenticated access")
    public void testLogoutAndRouteProtection() {
        HomePage homePage = loginPage.loginExpectingSuccess(
                ConfigReader.get("standard.username"),
                ConfigReader.get("standard.password")
        );
        Assert.assertTrue(homePage.isOnHomePage());

        homePage.logout();
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "User should return to Login screen after logout.");

        driver.get(ConfigReader.get("base.url") + "/inventory.html");
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Direct unauthenticated visit to /inventory.html must fail.");
        Assert.assertEquals(
                loginPage.getErrorMessageText(),
                "Epic sadface: You can only access '/inventory.html' when you are logged in."
        );
    }
}
