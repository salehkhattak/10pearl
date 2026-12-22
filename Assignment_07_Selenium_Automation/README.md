# Assignment No. 7 — Selenium WebDriver & TestNG Automation Framework

**Intern:** Saleh Khattak  
**Application Under Test (AUT):** [SauceDemo Web Application (`https://www.saucedemo.com`)](https://www.saucedemo.com)  
**Tech Stack:** Java `17`, Selenium WebDriver `4.27.0`, TestNG `7.10.2`, Apache Maven  
**Design Pattern:** Page Object Model (POM) + Reusable Custom Action Utilities + Centralized Configuration & Listener  

---

## 1. Project Overview

This project implements a modular, maintainable UI test automation framework using **Java**, **Selenium WebDriver 4**, and **TestNG**. It simulates real user journeys across authentication, dashboard/homepage verification, and multi-page product catalog navigation while enforcing industry best practices:

- **Automatic Browser Driver Resolution:** Uses Selenium 4's built-in **Selenium Manager** (`selenium-java 4.27.0`), automatically resolving ChromeDriver, EdgeDriver, or GeckoDriver without hardcoded binary paths.
- **Page Object Model (`src/main/java/com/tenpearls/automation/pages/`):** Strictly separates DOM locators and page actions (`BasePage`, `LoginPage`, `HomePage`, `ProductDetailsPage`) from TestNG test assertions.
- **Reusable Custom Commands (`ElementActions.java`):** Wraps explicit `WebDriverWait` synchronization around clicking, typing, reading text/attributes, scrolling, URL checks, and `<select>` dropdown handling.
- **Resilient Test Lifecycle (`BaseTest` & `TestListener`):** Thread-safe `ThreadLocal<WebDriver>` management, CLI headless/browser overrides, console execution reporting, and automatic PNG screenshot capture on failure.

---

## 2. Project Directory Structure

```text
Assignment_07_Selenium_Automation/
├── pom.xml                                                         # Maven build, Selenium 4.27.0 & TestNG 7.10.2 dependencies
├── testng.xml                                                      # TestNG suite XML orchestrating all 3 test classes & listener
├── README.md                                                       # Setup, architecture & execution documentation
└── src/
    ├── main/
    │   ├── java/com/tenpearls/automation/
    │   │   ├── pages/                                              # Task 6: Page Object Model (POM) Layer
    │   │   │   ├── BasePage.java                                   # Abstract parent sharing WebDriver & ElementActions
    │   │   │   ├── LoginPage.java                                  # Login locators, auth actions & error banner getters
    │   │   │   ├── HomePage.java                                   # Homepage/Inventory UI, burger menu, sorting & cards
    │   │   │   └── ProductDetailsPage.java                         # Product detail attributes, cart toggle & back navigation
    │   │   └── utils/                                              # Task 5: Custom Commands & Framework Utilities
    │   │       ├── ConfigReader.java                               # Loads config.properties with -D CLI override support
    │   │       ├── DriverFactory.java                              # ThreadLocal WebDriver factory (Chrome / Edge / Firefox)
    │   │       ├── ElementActions.java                             # Reusable custom commands (click, type, wait, dropdowns)
    │   │       └── ScreenshotUtils.java                            # Automatic timestamped failure screenshot utility
    │   └── resources/
    │       └── config.properties                                   # Centralized URL, browser, wait timeouts & test accounts
    └── test/
        └── java/com/tenpearls/automation/
            ├── base/
            │   └── BaseTest.java                                   # @BeforeMethod setup & @AfterMethod screenshot + teardown
            ├── listeners/
            │   └── TestListener.java                               # TestNG ITestListener suite & test execution logger
            └── tests/                                              # Automated TestNG Test Suites
                ├── LoginFailureTest.java                           # Task 2: Negative login & error message validations (6 tests)
                ├── LoginSuccessAndHomepageTest.java                # Task 3: Valid login, homepage UI & sidebar menu (4 tests)
                └── ProductNavigationTest.java                      # Task 4: Product navigation, DataProvider & sorting (7 runs)
```

---

## 3. Automated Test Suite Coverage (`15` Test Methods / `17` TestNG Executions)

### Suite 1: Login Failure Scenarios (`LoginFailureTest.java`)
| Test ID | Method | Validation |
| :--- | :--- | :--- |
| `TC-SEL-01` | `testInvalidUsernameAndInvalidPassword` | Verifies credential mismatch error banner and confirms user stays on Login page |
| `TC-SEL-02` | `testValidUsernameWithIncorrectPassword` | Verifies mismatch error message when valid username is paired with wrong password |
| `TC-SEL-03` | `testLockedOutUserLoginAttempt` | Verifies `"Epic sadface: Sorry, this user has been locked out."` for `locked_out_user` |
| `TC-SEL-04` | `testEmptyUsernameLoginAttempt` | Verifies `"Epic sadface: Username is required"` when username is blank |
| `TC-SEL-05` | `testEmptyPasswordLoginAttempt` | Verifies `"Epic sadface: Password is required"` when password is blank |
| `TC-SEL-06` | `testDismissLoginErrorMessageBanner` | Clicks error dismiss (`X`) button and verifies error banner is removed from DOM |

### Suite 2: Login Success & Homepage Validation (`LoginSuccessAndHomepageTest.java`)
| Test ID | Method | Validation |
| :--- | :--- | :--- |
| `TC-SEL-07` | `testSuccessfulLoginRedirectsToHomepage` | Authenticates `standard_user` and validates `/inventory.html` URL & `Products` title |
| `TC-SEL-08` | `testHomepagePrimaryUiComponents` | Uses `SoftAssert` to verify `Swag Labs` logo, burger menu, cart icon, sort filter, 6 products, and footer |
| `TC-SEL-09` | `testNavigationSidebarMenuItems` | Opens burger menu and validates `All Items`, `About` (`https://saucelabs.com/`), `Logout`, and `Reset App State` |
| `TC-SEL-10` | `testLogoutAndRouteProtection` | Logs out via sidebar menu and confirms direct unauthenticated access to `/inventory.html` is blocked |

### Suite 3: Product Navigation & Validation (`ProductNavigationTest.java`)
| Test ID | Method | Validation |
| :--- | :--- | :--- |
| `TC-SEL-11` | `testCatalogProductListingsAndPrices` | Validates all 6 catalog item titles and verifies positive numeric prices (`> $0.00`) |
| `TC-SEL-12` | `testNavigateToProductDetailsAndValidateAttributes` | `@DataProvider` (`3` items: *Backpack*, *Fleece Jacket*, *Onesie*) validating title, price, description, image, availability, and `Back to products` |
| `TC-SEL-13` | `testProductAvailabilityAndCartToggleOnDetailsPage` | Validates `Add to cart -> Remove` button state transition and shopping cart badge count (`0 -> 1 -> 0`) |
| `TC-SEL-14` | `testNavigateToProductDetailsViaImageClick` | Clicks `Sauce Labs Bike Light` product image and validates detail view & `$9.99` price |
| `TC-SEL-15` | `testCatalogSortingByPriceAndName` | Validates `<select>` sorting for `Price (low to high)` (numeric ascending) and `Name (Z to A)` (reverse alphabetical) |

---

## 4. Reusable Custom Commands (`ElementActions.java`)

- `waitForVisibility(By locator)` / `waitForClickable(By locator)` / `waitForAllVisible(By locator)`
- `clickElement(By locator)` — Explicitly waits until element is clickable before clicking.
- `enterText(By locator, String text)` — Waits for visibility, clears existing input, and types text.
- `getElementText(By locator)` / `getAttributeValue(By locator, String attributeName)`
- `isElementDisplayed(By locator)` / `isElementVisibleAfterWait(By locator)` / `isElementEnabled(By locator)`
- `selectDropdownByVisibleText(By locator, String text)` / `selectDropdownByValue(By locator, String value)`
- `scrollToElement(By locator)` — Centers target element in viewport via `JavascriptExecutor`.
- `waitForUrlContains(String expectedFragment)` — Synchronizes on URL route transitions.

---

## 5. Setup & Execution Instructions

### Prerequisites
- **Java JDK `17+`**
- **Apache Maven `3.8+`**
- **Google Chrome** (default), **Microsoft Edge**, or **Mozilla Firefox**

### Option A: Run via Maven CLI
```bash
cd Assignment_07_Selenium_Automation

# Run full TestNG suite in Chrome (headed mode)
mvn clean test

# Run full TestNG suite in Headless Chrome (CI/CD friendly)
mvn clean test -Dheadless=true

# Run using Microsoft Edge or Firefox
mvn clean test -Dbrowser=edge
mvn clean test -Dbrowser=firefox
```

### Option B: Run via IntelliJ IDEA / Eclipse
1. Open **IntelliJ IDEA** or **Eclipse** and select **Open / Import Existing Maven Project** pointing to `Assignment_07_Selenium_Automation/pom.xml`.
2. Allow Maven to index dependencies (`selenium-java` and `testng`).
3. Right-click [`testng.xml`](testng.xml) and select **Run `'.../testng.xml'`**.
4. View TestNG HTML reports under `target/surefire-reports/index.html` (Maven) or `test-output/index.html` (IDE).
