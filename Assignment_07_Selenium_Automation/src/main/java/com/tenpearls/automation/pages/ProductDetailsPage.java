package com.tenpearls.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Assignment No. 7 — Task 6: Page Object Model (ProductDetailsPage)
 * Encapsulates individual product page locators, metadata getters,
 * availability checks, cart button actions, and back-to-catalog navigation.
 */
public class ProductDetailsPage extends BasePage {

    private final By backToProductsButton = By.cssSelector("[data-test='back-to-products'], #back-to-products");
    private final By productNameHeader = By.cssSelector(".inventory_details_name");
    private final By productDescription = By.cssSelector(".inventory_details_desc");
    private final By productPrice = By.cssSelector(".inventory_details_price");
    private final By productImage = By.cssSelector("img.inventory_details_img");
    private final By cartActionButton = By.cssSelector(".btn_inventory");
    private final By shoppingCartBadge = By.cssSelector(".shopping_cart_badge");

    public ProductDetailsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isOnProductDetailsPage() {
        return actions.waitForUrlContains("/inventory-item.html?id=")
                && actions.isElementVisibleAfterWait(backToProductsButton);
    }

    public String getProductName() {
        return actions.getElementText(productNameHeader);
    }

    public String getProductPrice() {
        return actions.getElementText(productPrice);
    }

    public String getProductDescription() {
        return actions.getElementText(productDescription);
    }

    public boolean isProductImageDisplayed() {
        return actions.isElementVisibleAfterWait(productImage);
    }

    public boolean isProductAvailableToAddToCart() {
        return actions.isElementVisibleAfterWait(cartActionButton)
                && actions.isElementEnabled(cartActionButton)
                && "Add to cart".equalsIgnoreCase(actions.getElementText(cartActionButton));
    }

    public String getCartActionButtonText() {
        return actions.getElementText(cartActionButton);
    }

    public ProductDetailsPage clickAddToCart() {
        if ("Add to cart".equalsIgnoreCase(getCartActionButtonText())) {
            actions.clickElement(cartActionButton);
        }
        return this;
    }

    public ProductDetailsPage clickRemoveFromCart() {
        if ("Remove".equalsIgnoreCase(getCartActionButtonText())) {
            actions.clickElement(cartActionButton);
        }
        return this;
    }

    public int getCartBadgeCount() {
        if (!actions.isElementDisplayed(shoppingCartBadge)) {
            return 0;
        }
        return Integer.parseInt(actions.getElementText(shoppingCartBadge));
    }

    public HomePage clickBackToProducts() {
        actions.clickElement(backToProductsButton);
        return new HomePage(driver);
    }
}
