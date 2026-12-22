# Assignment No. 6 — Cypress UI Automation (`SauceDemo`)

**Intern:** Saleh Khattak  
**Application Under Test (AUT):** [SauceDemo E-Commerce Web App](https://www.saucedemo.com)  
**Framework:** Cypress `13.x` (Node.js)  
**Architecture:** Page Object Model (POM) + Reusable Custom Commands + Fixture-Driven Test Suites  

---

## 1. Project Overview

This automation suite validates end-to-end user workflows on the **SauceDemo** web application (`https://www.saucedemo.com`) using **Cypress**. The repository is structured around maintainable automation engineering standards:

- **Page Object Model (`cypress/pages/`)** isolating DOM selectors and page behaviors (`LoginPage`, `InventoryPage`, `ProductPage`) from test assertions.
- **Reusable Custom Commands (`cypress/support/commands.js`)** eliminating code duplication for authentication (`cy.login`, `cy.loginAsStandardUser`, `cy.logoutFromSauceDemo`), product navigation (`cy.navigateToProduct`), catalog sorting (`cy.sortProductsBy`), and element interaction (`cy.getByTestId`, `cy.typeText`, `cy.clickElement`).
- **Externalized Test Data (`cypress/fixtures/`)** managing user roles, expected error messages (`users.json`), and complete product catalog metadata (`products.json`).

---

## 2. Folder Structure

```text
Assignment_06_Cypress_Automation/
├── package.json                                            # Node dependencies & Cypress test runner scripts
├── cypress.config.js                                       # Cypress baseUrl, viewport, timeouts & folder config
├── README.md                                               # Setup, architecture & execution guide
└── cypress/
    ├── e2e/                                                # Automated End-to-End Test Specifications
    │   ├── 01_login_failure.cy.js                          # Task 2: Negative login & error banner scenarios (6 tests)
    │   ├── 02_login_success_and_homepage.cy.js             # Task 3: Valid login, homepage UI & sidebar menu (4 tests)
    │   └── 03_product_navigation_and_validation.cy.js      # Task 4: Catalog cards, product pages & sorting (5 tests)
    ├── fixtures/                                           # External JSON test data
    │   ├── users.json                                      # User credentials & expected validation messages
    │   └── products.json                                   # All 6 SauceDemo product titles, prices & descriptions
    ├── pages/                                              # Task 6: Page Object Model (POM) classes
    │   ├── LoginPage.js                                    # Login form locators, actions & error assertions
    │   ├── InventoryPage.js                                # Homepage/Inventory locators, burger menu, sorting & cards
    │   └── ProductPage.js                                  # Individual product detail page locators & cart controls
    └── support/                                            # Task 5: Custom Cypress commands & global hooks
        ├── commands.js                                     # Reusable Cypress.Commands definitions
        └── e2e.js                                          # Global support entry file
```

---

## 3. Automated Test Coverage (`15` Test Cases)

### Suite 1: Login Failure Scenarios (`01_login_failure.cy.js`)
| Test ID | Scenario | Validation |
| :--- | :--- | :--- |
| `TC-CY-01` | Invalid username & invalid password | Verifies `"Epic sadface: Username and password do not match any user in this service"` and no redirect |
| `TC-CY-02` | Valid username with incorrect password | Verifies credential mismatch error message |
| `TC-CY-03` | Locked-out user (`locked_out_user`) | Verifies `"Epic sadface: Sorry, this user has been locked out."` |
| `TC-CY-04` | Empty username submission | Verifies `"Epic sadface: Username is required"` |
| `TC-CY-05` | Empty password submission | Verifies `"Epic sadface: Password is required"` |
| `TC-CY-06` | Dismiss error notification banner | Verifies clicking the error dismiss (`X`) button clears `[data-test="error"]` from DOM |

### Suite 2: Login Success & Homepage UI Validation (`02_login_success_and_homepage.cy.js`)
| Test ID | Scenario | Validation |
| :--- | :--- | :--- |
| `TC-CY-07` | Standard user login (`standard_user`) | Verifies successful redirect to `/inventory.html` and `Products` header |
| `TC-CY-08` | Homepage core UI elements | Verifies `Swag Labs` logo, burger menu, shopping cart icon, sort dropdown, 6 product cards, and footer |
| `TC-CY-09` | Sidebar burger navigation menu | Opens menu and validates `All Items`, `About` (`https://saucelabs.com/`), `Logout`, and `Reset App State` |
| `TC-CY-10` | User logout & route protection | Logs out to Login screen and confirms unauthenticated visit to `/inventory.html` is blocked |

### Suite 3: Product Navigation & Detail Validation (`03_product_navigation_and_validation.cy.js`)
| Test ID | Scenario | Validation |
| :--- | :--- | :--- |
| `TC-CY-11` | Complete product catalog verification | Validates exact title, `$XX.XX` price, description, image, and `Add to cart` button across all 6 items |
| `TC-CY-12` | Individual product page & cart toggle | Opens `Sauce Labs Backpack`, verifies name, `$29.99`, description, image `naturalWidth > 0`, and `Add to cart` / `Remove` badge state |
| `TC-CY-13` | Multi-product navigation & back flow | Navigates `Catalog -> Fleece Jacket -> Back to products -> Onesie -> Back to products` |
| `TC-CY-14` | Product navigation via thumbnail image | Clicks `Sauce Labs Bike Light` image thumbnail and verifies product detail page (`$9.99`) |
| `TC-CY-15` | Catalog sorting validation | Validates numeric ascending order for `Price (low to high)` and reverse alphabetical order for `Name (Z to A)` |

---

## 4. Custom Commands Reference (`cypress/support/commands.js`)

- `cy.getByTestId(testId)` — Selects element matching `[data-test="<testId>"]`.
- `cy.typeText(selector, value, options)` — Ensures input visibility, clears existing input, and types text.
- `cy.clickElement(selector)` — Asserts element visibility before clicking.
- `cy.login(username, password)` — Navigates to `/` and submits credentials via `LoginPage`.
- `cy.loginAsStandardUser()` — Logs in using `standard_user` fixture data and confirms `/inventory.html` load.
- `cy.logoutFromSauceDemo()` — Opens sidebar burger menu, clicks `Logout`, and verifies login page state.
- `cy.navigateToProduct(productName)` — Clicks product title on catalog and verifies `/inventory-item.html` transition.
- `cy.addProductToCartByName(productName)` — Clicks `Add to cart` on the matching inventory card.
- `cy.sortProductsBy(sortOptionValue)` — Selects sort option (`az`, `za`, `lohi`, `hilo`).

---

## 5. Setup & Execution Instructions

### Prerequisites
- **Node.js** `v18+` and **npm** installed
- Google Chrome, Microsoft Edge, or Electron (bundled with Cypress)

### 1. Install Dependencies
```bash
cd Assignment_06_Cypress_Automation
npm install
```

### 2. Run Headless Execution (CLI)
```bash
npm test
# or run explicitly in Chrome:
npm run cy:run:chrome
```

### 3. Open Interactive Cypress Test Runner
```bash
npm run cy:open
```
