/**
 * Assignment No. 6 — Task 4: Automate Product Navigation and Validation
 * Validates product catalog listings, product detail page navigation, item attributes, and sorting.
 */

import InventoryPage from '../pages/InventoryPage';
import ProductPage from '../pages/ProductPage';

describe('SauceDemo — Product Catalog Navigation & Detail Page Validation', () => {
  let catalog;

  before(() => {
    cy.fixture('products').then((data) => {
      catalog = data;
    });
  });

  beforeEach(() => {
    cy.loginAsStandardUser();
  });

  it('TC-CY-11: Should display accurate names, prices, descriptions, images, and action buttons for all 6 products', () => {
    InventoryPage.elements.inventoryItems().should('have.length', catalog.totalCount);
    catalog.items.forEach((product) => {
      InventoryPage.verifyProductListingCard(product);
    });
  });

  it('TC-CY-12: Should navigate to Sauce Labs Backpack detail page and validate product details and cart availability', () => {
    const backpack = catalog.items[0];

    cy.navigateToProduct(backpack.name);
    ProductPage.verifyProductDetails(backpack).verifyAddToCartAvailable();

    ProductPage.clickAddToCart().verifyRemoveButtonDisplayed();
    InventoryPage.verifyCartBadgeCount(1);

    ProductPage.clickRemoveFromCart().verifyAddToCartAvailable();
    InventoryPage.verifyCartBadgeCount(0);
  });

  it('TC-CY-13: Should navigate across multiple product detail pages and return seamlessly to the catalog', () => {
    const jacket = catalog.items.find((p) => p.name === 'Sauce Labs Fleece Jacket');
    const onesie = catalog.items.find((p) => p.name === 'Sauce Labs Onesie');

    cy.navigateToProduct(jacket.name);
    ProductPage.verifyProductDetails(jacket);
    ProductPage.goBackToProducts();
    InventoryPage.verifyOnHomepage();

    cy.navigateToProduct(onesie.name);
    ProductPage.verifyProductDetails(onesie);
    ProductPage.goBackToProducts();
    InventoryPage.verifyOnHomepage();
  });

  it('TC-CY-14: Should open the product detail page when clicking a product thumbnail image', () => {
    const bikeLight = catalog.items.find((p) => p.name === 'Sauce Labs Bike Light');

    InventoryPage.openProductByImage(bikeLight.name);
    ProductPage.verifyProductDetails(bikeLight);
  });

  it('TC-CY-15: Should sort product listings accurately by Price (low to high) and Name (Z to A)', () => {
    cy.sortProductsBy('lohi');
    InventoryPage.elements.inventoryItemPrices().then(($prices) => {
      const numericPrices = [...$prices].map((el) => parseFloat(el.innerText.replace('$', '')));
      const sortedAscending = [...numericPrices].sort((a, b) => a - b);
      expect(numericPrices).to.deep.equal(sortedAscending);
    });

    cy.sortProductsBy('za');
    InventoryPage.elements.inventoryItemNames().then(($names) => {
      const actualNames = [...$names].map((el) => el.innerText.trim());
      const sortedZtoA = [...actualNames].sort().reverse();
      expect(actualNames).to.deep.equal(sortedZtoA);
    });
  });
});
