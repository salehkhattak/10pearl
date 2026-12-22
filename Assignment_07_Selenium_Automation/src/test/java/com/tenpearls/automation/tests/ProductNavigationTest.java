package com.tenpearls.automation.tests;

import com.tenpearls.automation.base.BaseTest;
import com.tenpearls.automation.pages.HomePage;
import com.tenpearls.automation.pages.ProductDetailsPage;
import com.tenpearls.automation.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Assignment No. 7 — Task 4: Automate Product Navigation and Validation
 * Automates navigation across product listings and product detail pages,
 * validating product names, prices, descriptions, images, cart availability, and sorting.
 */
public class ProductNavigationTest extends BaseTest {

    @DataProvider(name = "productCatalogData")
    public Object[][] productCatalogData() {
        return new Object[][]{
                {
                        "Sauce Labs Backpack",
                        "$29.99",
                        "carry.allTheThings() with the sleek, streamlined Sly Pack that melds uncompromising style with unequaled laptop and tablet protection."
                },
                {
                        "Sauce Labs Fleece Jacket",
                        "$49.99",
                        "It's not every day that you come across a midweight quarter-zip fleece jacket capable of handling everything from a relaxing day outdoors to a busy day at the office."
                },
                {
                        "Sauce Labs Onesie",
                        "$7.99",
                        "Rib snap infant onesie for the junior automation engineer in development. Reinforced 3-snap bottom closure, two-needle hemmed sleeved and bottom won't unravel."
                }
        };
    }

    private HomePage loginAsStandardUser() {
        HomePage homePage = loginPage.loginExpectingSuccess(
                ConfigReader.get("standard.username"),
                ConfigReader.get("standard.password")
        );
        Assert.assertTrue(homePage.isOnHomePage(), "Expected homepage after standard_user login.");
        return homePage;
    }

    @Test(priority = 1, description = "TC-SEL-11: Verify all 6 expected products appear in the catalog with valid positive prices")
    public void testCatalogProductListingsAndPrices() {
        HomePage homePage = loginAsStandardUser();

        List<String> actualNames = homePage.getAllProductNames();
        Assert.assertEquals(actualNames.size(), 6, "Catalog must contain 6 products.");
        Assert.assertTrue(actualNames.contains("Sauce Labs Backpack"));
        Assert.assertTrue(actualNames.contains("Sauce Labs Bike Light"));
        Assert.assertTrue(actualNames.contains("Sauce Labs Bolt T-Shirt"));
        Assert.assertTrue(actualNames.contains("Sauce Labs Fleece Jacket"));
        Assert.assertTrue(actualNames.contains("Sauce Labs Onesie"));
        Assert.assertTrue(actualNames.contains("Test.allTheThings() T-Shirt (Red)"));

        List<Double> prices = homePage.getAllProductNumericPrices();
        for (Double price : prices) {
            Assert.assertTrue(price > 0.0, "Every product price must be greater than $0.00.");
        }
    }

    @Test(
            priority = 2,
            dataProvider = "productCatalogData",
            description = "TC-SEL-12: Navigate to product detail pages and validate name, price, description, image, and availability"
    )
    public void testNavigateToProductDetailsAndValidateAttributes(
            String expectedName,
            String expectedPrice,
            String expectedDescription
    ) {
        HomePage homePage = loginAsStandardUser();
        Assert.assertEquals(homePage.getCatalogPriceForProduct(expectedName), expectedPrice);

        ProductDetailsPage productPage = homePage.openProductByName(expectedName);
        Assert.assertTrue(productPage.isOnProductDetailsPage(), "Should navigate to /inventory-item.html.");
        Assert.assertEquals(productPage.getProductName(), expectedName, "Product title mismatch.");
        Assert.assertEquals(productPage.getProductPrice(), expectedPrice, "Product price mismatch.");
        Assert.assertEquals(productPage.getProductDescription(), expectedDescription, "Product description mismatch.");
        Assert.assertTrue(productPage.isProductImageDisplayed(), "Product detail image must be displayed.");
        Assert.assertTrue(productPage.isProductAvailableToAddToCart(), "Product must be available to add to cart.");

        HomePage returnedHome = productPage.clickBackToProducts();
        Assert.assertTrue(returnedHome.isOnHomePage(), "Back to products button must return user to catalog.");
    }

    @Test(priority = 3, description = "TC-SEL-13: Validate Add to Cart and Remove availability toggle on Product Detail page")
    public void testProductAvailabilityAndCartToggleOnDetailsPage() {
        HomePage homePage = loginAsStandardUser();
        ProductDetailsPage productPage = homePage.openProductByName("Sauce Labs Backpack");

        Assert.assertTrue(productPage.isProductAvailableToAddToCart());
        Assert.assertEquals(productPage.getCartBadgeCount(), 0);

        productPage.clickAddToCart();
        Assert.assertEquals(productPage.getCartActionButtonText(), "Remove", "Button must switch to 'Remove'.");
        Assert.assertEquals(productPage.getCartBadgeCount(), 1, "Shopping cart badge must increment to 1.");

        productPage.clickRemoveFromCart();
        Assert.assertTrue(productPage.isProductAvailableToAddToCart(), "Button must revert to 'Add to cart'.");
        Assert.assertEquals(productPage.getCartBadgeCount(), 0, "Shopping cart badge must clear to 0.");
    }

    @Test(priority = 4, description = "TC-SEL-14: Verify clicking a product thumbnail image navigates to its Product Detail page")
    public void testNavigateToProductDetailsViaImageClick() {
        HomePage homePage = loginAsStandardUser();
        ProductDetailsPage productPage = homePage.openProductByImage("Sauce Labs Bike Light");

        Assert.assertTrue(productPage.isOnProductDetailsPage());
        Assert.assertEquals(productPage.getProductName(), "Sauce Labs Bike Light");
        Assert.assertEquals(productPage.getProductPrice(), "$9.99");
    }

    @Test(priority = 5, description = "TC-SEL-15: Validate product catalog sorting by Price (low to high) and Name (Z to A)")
    public void testCatalogSortingByPriceAndName() {
        HomePage homePage = loginAsStandardUser();

        // Price (low to high)
        homePage.sortProductsByValue("lohi");
        List<Double> actualPrices = homePage.getAllProductNumericPrices();
        List<Double> expectedSortedPrices = new ArrayList<>(actualPrices);
        Collections.sort(expectedSortedPrices);
        Assert.assertEquals(actualPrices, expectedSortedPrices, "Catalog should be sorted ascending by numeric price.");

        // Name (Z to A)
        homePage.sortProductsByVisibleText("Name (Z to A)");
        List<String> actualNames = homePage.getAllProductNames();
        List<String> expectedReverseNames = new ArrayList<>(actualNames);
        expectedReverseNames.sort(Collections.reverseOrder());
        Assert.assertEquals(actualNames, expectedReverseNames, "Catalog should be sorted descending (Z to A) by title.");
    }
}
