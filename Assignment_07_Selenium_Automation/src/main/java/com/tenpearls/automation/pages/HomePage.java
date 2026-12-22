package com.tenpearls.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Assignment No. 7 — Task 6: Page Object Model (HomePage / Inventory Catalog)
 * Encapsulates homepage header, sidebar navigation menu, product catalog cards,
 * sorting filter, and shopping cart badge actions.
 */
public class HomePage extends BasePage {

    private final By appLogo = By.cssSelector(".app_logo");
    private final By pageHeaderTitle = By.cssSelector(".title");
    private final By burgerMenuButton = By.id("react-burger-menu-btn");
    private final By closeBurgerMenuButton = By.id("react-burger-cross-btn");
    private final By allItemsSidebarLink = By.id("inventory_sidebar_link");
    private final By aboutSidebarLink = By.id("about_sidebar_link");
    private final By logoutSidebarLink = By.id("logout_sidebar_link");
    private final By resetAppStateSidebarLink = By.id("reset_sidebar_link");

    private final By shoppingCartLink = By.cssSelector(".shopping_cart_link");
    private final By shoppingCartBadge = By.cssSelector(".shopping_cart_badge");
    private final By sortDropdown = By.cssSelector(".product_sort_container");

    private final By inventoryItems = By.cssSelector(".inventory_item");
    private final By inventoryItemNames = By.cssSelector(".inventory_item_name");
    private final By inventoryItemPrices = By.cssSelector(".inventory_item_price");
    private final By footerContainer = By.cssSelector("footer.footer");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public boolean isOnHomePage() {
        return actions.waitForUrlContains("/inventory.html")
                && actions.isElementVisibleAfterWait(pageHeaderTitle);
    }

    public String getAppLogoText() {
        return actions.getElementText(appLogo);
    }

    public String getPageHeaderText() {
        return actions.getElementText(pageHeaderTitle);
    }

    public boolean isShoppingCartIconDisplayed() {
        return actions.isElementVisibleAfterWait(shoppingCartLink);
    }

    public boolean isSortDropdownDisplayed() {
        return actions.isElementVisibleAfterWait(sortDropdown);
    }

    public boolean isBurgerMenuButtonDisplayed() {
        return actions.isElementVisibleAfterWait(burgerMenuButton);
    }

    public boolean isFooterDisplayed() {
        return actions.isElementVisibleAfterWait(footerContainer);
    }

    public int getDisplayedProductCount() {
        return actions.waitForAllVisible(inventoryItems).size();
    }

    public HomePage openNavigationMenu() {
        actions.clickElement(burgerMenuButton);
        actions.waitForVisibility(logoutSidebarLink);
        return this;
    }

    public HomePage closeNavigationMenu() {
        actions.clickElement(closeBurgerMenuButton);
        actions.waitForInvisibility(logoutSidebarLink);
        return this;
    }

    public boolean areNavigationMenuItemsVisible() {
        return actions.isElementVisibleAfterWait(allItemsSidebarLink)
                && actions.isElementVisibleAfterWait(aboutSidebarLink)
                && actions.isElementVisibleAfterWait(logoutSidebarLink)
                && actions.isElementVisibleAfterWait(resetAppStateSidebarLink);
    }

    public String getAboutSidebarHref() {
        return actions.getAttributeValue(aboutSidebarLink, "href");
    }

    public LoginPage logout() {
        openNavigationMenu();
        actions.clickElement(logoutSidebarLink);
        return new LoginPage(driver);
    }

    public HomePage sortProductsByValue(String optionValue) {
        actions.selectDropdownByValue(sortDropdown, optionValue);
        return this;
    }

    public HomePage sortProductsByVisibleText(String visibleText) {
        actions.selectDropdownByVisibleText(sortDropdown, visibleText);
        return this;
    }

    public List<String> getAllProductNames() {
        return actions.waitForAllVisible(inventoryItemNames)
                .stream()
                .map(el -> el.getText().trim())
                .collect(Collectors.toList());
    }

    public List<Double> getAllProductNumericPrices() {
        return actions.waitForAllVisible(inventoryItemPrices)
                .stream()
                .map(el -> Double.parseDouble(el.getText().replace("$", "").trim()))
                .collect(Collectors.toList());
    }

    public boolean isProductPresentInCatalog(String productName) {
        return getAllProductNames().contains(productName);
    }

    public String getCatalogPriceForProduct(String productName) {
        By priceLocator = By.xpath(
                "//div[contains(@class,'inventory_item') and .//div[contains(@class,'inventory_item_name') and normalize-space()=\""
                        + productName + "\"]]//div[contains(@class,'inventory_item_price')]"
        );
        return actions.getElementText(priceLocator);
    }

    public ProductDetailsPage openProductByName(String productName) {
        By productTitleLink = By.xpath(
                "//div[contains(@class,'inventory_item_name') and normalize-space()=\"" + productName + "\"]"
        );
        actions.scrollToElement(productTitleLink);
        actions.clickElement(productTitleLink);
        return new ProductDetailsPage(driver);
    }

    public ProductDetailsPage openProductByImage(String productName) {
        By productImageLocator = By.xpath(
                "//div[contains(@class,'inventory_item') and .//div[contains(@class,'inventory_item_name') and normalize-space()=\""
                        + productName + "\"]]//img[contains(@class,'inventory_item_img')]"
        );
        actions.scrollToElement(productImageLocator);
        actions.clickElement(productImageLocator);
        return new ProductDetailsPage(driver);
    }

    public int getShoppingCartBadgeCount() {
        if (!actions.isElementDisplayed(shoppingCartBadge)) {
            return 0;
        }
        return Integer.parseInt(actions.getElementText(shoppingCartBadge));
    }
}
