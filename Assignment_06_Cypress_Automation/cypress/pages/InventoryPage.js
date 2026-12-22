/**
 * Page Object Model: InventoryPage (Homepage / Product Listing)
 * Encapsulates SauceDemo inventory catalog locators, navigation actions, and homepage assertions.
 */
class InventoryPage {
  elements = {
    appLogo: () => cy.get('.app_logo'),
    pageTitle: () => cy.get('.title'),
    burgerMenuButton: () => cy.get('#react-burger-menu-btn'),
    closeMenuButton: () => cy.get('#react-burger-cross-btn'),
    sidebarAllItemsLink: () => cy.get('#inventory_sidebar_link'),
    sidebarAboutLink: () => cy.get('#about_sidebar_link'),
    sidebarLogoutLink: () => cy.get('#logout_sidebar_link'),
    sidebarResetLink: () => cy.get('#reset_sidebar_link'),
    shoppingCartLink: () => cy.get('.shopping_cart_link'),
    shoppingCartBadge: () => cy.get('.shopping_cart_badge'),
    sortDropdown: () => cy.get('[data-test="product-sort-container"], .product_sort_container'),
    inventoryContainer: () => cy.get('#inventory_container'),
    inventoryItems: () => cy.get('.inventory_item'),
    inventoryItemNames: () => cy.get('.inventory_item_name'),
    inventoryItemPrices: () => cy.get('.inventory_item_price'),
    inventoryItemDescriptions: () => cy.get('.inventory_item_desc'),
    footer: () => cy.get('footer.footer'),
    footerCopy: () => cy.get('.footer_copy'),
  };

  verifyOnHomepage() {
    cy.url().should('include', '/inventory.html');
    this.elements.pageTitle().should('be.visible').and('have.text', 'Products');
    return this;
  }

  verifyCoreHomepageUI() {
    this.verifyOnHomepage();
    this.elements.appLogo().should('be.visible').and('have.text', 'Swag Labs');
    this.elements.burgerMenuButton().should('be.visible').and('be.enabled');
    this.elements.shoppingCartLink().should('be.visible');
    this.elements.sortDropdown().should('be.visible');
    this.elements.inventoryItems().should('have.length', 6);
    this.elements.footer().should('be.visible');
    this.elements.footerCopy().should('contain.text', 'Sauce Labs');
    return this;
  }

  openBurgerMenu() {
    this.elements.burgerMenuButton().click();
    this.elements.sidebarLogoutLink().should('be.visible');
    return this;
  }

  closeBurgerMenu() {
    this.elements.closeMenuButton().click();
    return this;
  }

  verifySidebarNavigationMenu() {
    this.openBurgerMenu();
    this.elements.sidebarAllItemsLink().should('be.visible').and('have.text', 'All Items');
    this.elements
      .sidebarAboutLink()
      .should('be.visible')
      .and('have.text', 'About')
      .and('have.attr', 'href', 'https://saucelabs.com/');
    this.elements.sidebarLogoutLink().should('be.visible').and('have.text', 'Logout');
    this.elements.sidebarResetLink().should('be.visible').and('have.text', 'Reset App State');
    this.closeBurgerMenu();
    return this;
  }

  logout() {
    this.openBurgerMenu();
    this.elements.sidebarLogoutLink().click();
    return this;
  }

  getProductCardByName(productName) {
    return cy.contains('.inventory_item', productName);
  }

  verifyProductListingCard(product) {
    this.getProductCardByName(product.name).within(() => {
      cy.get('.inventory_item_name').should('be.visible').and('have.text', product.name);
      cy.get('.inventory_item_price').should('be.visible').and('have.text', product.price);
      cy.get('.inventory_item_desc').should('be.visible').and('have.text', product.description);
      cy.get('img.inventory_item_img').should('be.visible');
      cy.get('button.btn_inventory').should('be.visible').and('be.enabled');
    });
    return this;
  }

  openProductByName(productName) {
    cy.contains('.inventory_item_name', productName).click();
    return this;
  }

  openProductByImage(productName) {
    this.getProductCardByName(productName).find('img.inventory_item_img').click();
    return this;
  }

  addProductToCart(productName) {
    this.getProductCardByName(productName)
      .find('button.btn_inventory')
      .should('have.text', 'Add to cart')
      .click();
    return this;
  }

  selectSortOption(optionValue) {
    this.elements.sortDropdown().first().select(optionValue);
    return this;
  }

  verifyCartBadgeCount(expectedCount) {
    if (expectedCount === 0) {
      this.elements.shoppingCartBadge().should('not.exist');
    } else {
      this.elements
        .shoppingCartBadge()
        .should('be.visible')
        .and('have.text', String(expectedCount));
    }
    return this;
  }
}

export default new InventoryPage();
