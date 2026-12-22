/**
 * Page Object Model: ProductPage (Individual Product Details View)
 * Encapsulates SauceDemo product detail locators, validations, and navigation controls.
 */
class ProductPage {
  elements = {
    backToProductsButton: () => cy.get('[data-test="back-to-products"], #back-to-products'),
    productName: () => cy.get('.inventory_details_name'),
    productDescription: () => cy.get('.inventory_details_desc'),
    productPrice: () => cy.get('.inventory_details_price'),
    productImage: () => cy.get('img.inventory_details_img'),
    cartActionButton: () => cy.get('.btn_inventory, [data-test="add-to-cart"], [data-test="remove"]'),
    shoppingCartBadge: () => cy.get('.shopping_cart_badge'),
  };

  verifyOnProductDetailsPage() {
    cy.url().should('include', '/inventory-item.html?id=');
    this.elements.backToProductsButton().should('be.visible');
    return this;
  }

  verifyProductDetails({ name, price, description }) {
    this.verifyOnProductDetailsPage();
    this.elements.productName().should('be.visible').and('have.text', name);
    this.elements.productPrice().should('be.visible').and('have.text', price);
    this.elements.productDescription().should('be.visible').and('have.text', description);
    this.elements
      .productImage()
      .should('be.visible')
      .and(($img) => {
        expect($img[0].naturalWidth).to.be.greaterThan(0);
      });
    return this;
  }

  verifyAddToCartAvailable() {
    this.elements
      .cartActionButton()
      .first()
      .should('be.visible')
      .and('be.enabled')
      .and('have.text', 'Add to cart');
    return this;
  }

  clickAddToCart() {
    this.elements.cartActionButton().contains('Add to cart').click();
    return this;
  }

  verifyRemoveButtonDisplayed() {
    this.elements
      .cartActionButton()
      .first()
      .should('be.visible')
      .and('have.text', 'Remove');
    return this;
  }

  clickRemoveFromCart() {
    this.elements.cartActionButton().contains('Remove').click();
    return this;
  }

  goBackToProducts() {
    this.elements.backToProductsButton().first().click();
    return this;
  }
}

export default new ProductPage();
