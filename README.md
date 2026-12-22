# 10Pearls QA (Manual + Automation) Internship — Projects Repository

**Intern:** Saleh Khattak  
**Repository:** `https://github.com/salehkhattak/10pearl`  

This repository contains the complete deliverables for the **10Pearls QA (Manual + Automation) Internship** assignments, spanning **Manual QA Engineering** (*Requirement Analysis & BDD Gherkin*, *Test Planning & Testworthy Execution*, *Exploratory Bug Reporting & Release Notes*), **API & Performance Testing** (*Postman & Apache JMeter*), and **End-to-End UI Test Automation** (*Cypress* and *Java Selenium WebDriver + TestNG*).

---

## Quick Navigation & Submission Index

| Assignment | Core Deliverables | Direct File Links |
| :--- | :--- | :--- |
| **Assignment No. 1**<br>*Requirement Analysis* | Requirement Understanding, Functional & Non-Functional Requirements, User Stories, Gherkin Acceptance Criteria & Sprint Planning | • [Word Submission (`.docx`)](Online_Book_Store_Requirement_Analysis.docx)<br>• [Full Requirement Analysis & Sprint Plan (`.md`)](docs/Requirement_Analysis_Document.md)<br>• [BDD Gherkin Feature Files (`features/`)](features/) |
| **Assignment No. 2**<br>*Test Plan & Test Cases* | High-Level Test Plan, 30 Classified Testworthy Test Cases (`CSV` Export), and Testworthy Test Execution Report (`PDF`) | • [High-Level Test Plan (`.docx`)](Assignment_02_Test_Plan_and_Test_Cases/Online_Book_Store_Test_Plan.docx) \| [Markdown](Assignment_02_Test_Plan_and_Test_Cases/Test_Plan_Document.md)<br>• [Testworthy Test Cases Export (`.csv`)](Assignment_02_Test_Plan_and_Test_Cases/Testworthy_Test_Cases_Export.csv) \| [Catalog](Assignment_02_Test_Plan_and_Test_Cases/Test_Cases_Catalog.md)<br>• [Testworthy Execution Report (`.pdf`)](Assignment_02_Test_Plan_and_Test_Cases/Testworthy_Test_Execution_Report.pdf) \| [Markdown](Assignment_02_Test_Plan_and_Test_Cases/Test_Execution_Report.md) |
| **Assignment No. 3**<br>*Bug Reporting* | 20 Categorized Bug Reports (Functional, UI/Visual, Validation, Usability) + Release Notes in Multi-Sheet Excel Workbook | • [Bug Reports & Release Notes (`.xlsx`)](Assignment_03_Bug_Reporting/Bug_Reports_and_Release_Notes.xlsx)<br>• [Markdown Preview (`.md`)](Assignment_03_Bug_Reporting/Bug_Reports_and_Release_Notes.md) |
| **Assignment No. 4**<br>*API & Performance Testing* | Postman Collection (`GET`, `POST`, `PUT`, `DELETE` + `29` Automated Assertions), Postman Environment, Apache JMeter Load Test Plan (`.jmx`), `.jtl` Results, Listener Screenshots & PDF Report | • [Assignment 4 README & Analysis](Assignment_04_API_Testing/README.md)<br>• [Postman Collection (`.json`)](Assignment_04_API_Testing/postman/JSONPlaceholder_API_Testing.postman_collection.json) \| [Environment (`.json`)](Assignment_04_API_Testing/postman/JSONPlaceholder_Environment.postman_environment.json)<br>• [JMeter Test Plan (`.jmx`)](Assignment_04_API_Testing/jmeter/JSONPlaceholder_Load_Test_Plan.jmx) \| [Raw `.jtl` Log](Assignment_04_API_Testing/jmeter/results/jmeter_load_test_results.jtl)<br>• [Consolidated PDF Report](Assignment_04_API_Testing/reports/API_and_JMeter_Test_Report.pdf) \| [Summary PNG](Assignment_04_API_Testing/reports/JMeter_Summary_Report.png) \| [Results Tree PNG](Assignment_04_API_Testing/reports/JMeter_View_Results_Tree.png) |
| **Assignment No. 6**<br>*Cypress UI Automation* | Node.js Cypress E2E Automation Framework for **SauceDemo** using Page Object Model (POM), Custom Commands, Fixtures, and 15 Automated UI Tests | • [Assignment 6 README & Guide](Assignment_06_Cypress_Automation/README.md)<br>• [Cypress Config (`cypress.config.js`)](Assignment_06_Cypress_Automation/cypress.config.js) \| [`package.json`](Assignment_06_Cypress_Automation/package.json)<br>• [POM Page Classes (`cypress/pages/`)](Assignment_06_Cypress_Automation/cypress/pages/) \| [Custom Commands (`commands.js`)](Assignment_06_Cypress_Automation/cypress/support/commands.js)<br>• [E2E Test Suites (`cypress/e2e/`)](Assignment_06_Cypress_Automation/cypress/e2e/) |
| **Assignment No. 7**<br>*Selenium Automation* | Java 17 + Selenium WebDriver 4 + TestNG + Maven Automation Framework implementing Page Object Model (POM), Reusable Custom Action Utilities, Listener & 15 TestNG Test Methods (`17` Runs) | • [Assignment 7 README & Guide](Assignment_07_Selenium_Automation/README.md)<br>• [Maven `pom.xml`](Assignment_07_Selenium_Automation/pom.xml) \| [TestNG Suite (`testng.xml`)](Assignment_07_Selenium_Automation/testng.xml)<br>• [POM Page Classes (`pages/`)](Assignment_07_Selenium_Automation/src/main/java/com/tenpearls/automation/pages/) \| [Custom Action Utilities (`utils/`)](Assignment_07_Selenium_Automation/src/main/java/com/tenpearls/automation/utils/)<br>• [TestNG Test Suites (`tests/`)](Assignment_07_Selenium_Automation/src/test/java/com/tenpearls/automation/tests/) |

---

## Repository Directory Structure

```text
10pearl_internship/
├── README.md                                                     # Master portfolio index for all 10Pearls QA Internship assignments
├── .gitignore                                                    # Ignores node_modules/, target/, IDE metadata & temp artifacts
│
├── Online_Book_Store_Requirement_Analysis.docx                   # [Assignment 1] Word submission
├── docs/
│   └── Requirement_Analysis_Document.md                          # [Assignment 1] FRs, NFRs, User Stories, Gherkin & Sprint Plan
├── features/                                                     # [Assignment 1] Executable BDD Gherkin (.feature) suite
│   ├── authentication.feature
│   ├── catalog_and_search.feature
│   ├── shopping_cart.feature
│   ├── checkout_and_orders.feature
│   └── account_management.feature
│
├── Assignment_02_Test_Plan_and_Test_Cases/                       # [Assignment 2] Test Plan, Testworthy CSV & Execution Report
│   ├── Online_Book_Store_Test_Plan.docx
│   ├── Test_Plan_Document.md
│   ├── Testworthy_Test_Cases_Export.csv
│   ├── Test_Cases_Catalog.md
│   ├── Testworthy_Test_Execution_Report.pdf
│   └── Test_Execution_Report.md
│
├── Assignment_03_Bug_Reporting/                                  # [Assignment 3] Exploratory Bug Reports & Release Notes
│   ├── Bug_Reports_and_Release_Notes.xlsx
│   └── Bug_Reports_and_Release_Notes.md
│
├── Assignment_04_API_Testing/                                    # [Assignment 4] Postman API Automation & Apache JMeter Load Testing
│   ├── README.md
│   ├── postman/
│   │   ├── JSONPlaceholder_API_Testing.postman_collection.json
│   │   └── JSONPlaceholder_Environment.postman_environment.json
│   ├── jmeter/
│   │   ├── JSONPlaceholder_Load_Test_Plan.jmx
│   │   └── results/jmeter_load_test_results.jtl
│   └── reports/
│       ├── API_and_JMeter_Test_Report.pdf
│       ├── JMeter_Summary_Report.png
│       ├── JMeter_View_Results_Tree.png
│       └── JMeter_Performance_Charts.png
│
├── Assignment_06_Cypress_Automation/                             # [Assignment 6] Cypress E2E UI Automation (SauceDemo)
│   ├── README.md
│   ├── package.json
│   ├── cypress.config.js
│   └── cypress/
│       ├── e2e/
│       │   ├── 01_login_failure.cy.js
│       │   ├── 02_login_success_and_homepage.cy.js
│       │   └── 03_product_navigation_and_validation.cy.js
│       ├── fixtures/ (users.json, products.json)
│       ├── pages/ (LoginPage.js, InventoryPage.js, ProductPage.js)
│       └── support/ (commands.js, e2e.js)
│
└── Assignment_07_Selenium_Automation/                            # [Assignment 7] Java + Selenium WebDriver 4 + TestNG + Maven
    ├── README.md
    ├── pom.xml
    ├── testng.xml
    └── src/
        ├── main/
        │   ├── java/com/tenpearls/automation/
        │   │   ├── pages/ (BasePage, LoginPage, HomePage, ProductDetailsPage)
        │   │   └── utils/ (ConfigReader, DriverFactory, ElementActions, ScreenshotUtils)
        │   └── resources/config.properties
        └── test/
            └── java/com/tenpearls/automation/
                ├── base/BaseTest.java
                ├── listeners/TestListener.java
                └── tests/ (LoginFailureTest, LoginSuccessAndHomepageTest, ProductNavigationTest)
```

---

## Assignment Summaries

### 1. Assignment No. 1 — Requirement Analysis (`Online Book Store`)
- **Functional Requirements (`FR-01` – `FR-10`):** User Registration, Login & Auth, Paginated Catalog Browsing, Multi-Criteria Search, Book Details, Add to Cart, Update/Remove Cart, Checkout & Payment, Order Confirmation, and Account Management.
- **Non-Functional Requirements (`NFR-01` – `NFR-06`):** Page Load `<= 2.0s` / Search `<= 1.0s`, TLS 1.3 + PCI-DSS + OWASP Top 10 Security, WCAG 2.1 AA Accessibility, `99.9%` Uptime SLA, `5,000+` Concurrent User Scalability, and Cross-Browser Compatibility.
- **Agile Artifacts:** 10 structured User Stories (`US-01` – `US-10`), 10 Gherkin (`Given / When / Then`) scenarios across 5 `.feature` files, 2-Sprint Scrum Plan (43 Story Points), and Requirement Traceability Matrix (RTM).

---

### 2. Assignment No. 2 — Test Plan, Testworthy Suites & Test Execution
- **High-Level Master Test Plan (`TP-OBS-2026-V1.0`):** Covers Introduction, Scope (In/Out), Objectives, Environment, Testing Types, Testworthy Suite Structure, Entry/Suspension/Exit Criteria, Risks & Mitigations, and Deliverables.
- **Testworthy Suite Hierarchy (`30` Test Cases: `TC-OBS-001` – `TC-OBS-030`):** `8 Smoke` | `11 Regression` | `11 Negative` | `25 Automation Candidates (83.3%)`.
- **Test Run `TR-OBS-2026-R1` Execution Summary:** `24 / 30 Passed (80.0%)`, `4 Failed (13.3%)`, `2 Blocked (6.7%)`.

---

### 3. Assignment No. 3 — Bug Reporting & Release Notes
- **Multi-Sheet Excel Workbook (`Bug_Reports_and_Release_Notes.xlsx`):** `20` structured defects (`BUG-001` – `BUG-020`) across `Bug Reports` and executive `Release Notes` (`2 Critical`, `4 High`, `9 Medium`, `5 Low`).

---

### 4. Assignment No. 4 — API Functional & Performance Testing (`JSONPlaceholder`)
- **Postman Collection & Environment:** `8` organized REST API requests across `GET`, `POST`, `PUT`, and `DELETE` endpoints with **`29 / 29` passing automated assertions** validating HTTP status codes (`200`, `201`, `404`), response latency (`< 2500 ms`), JSON schema/headers, and exact field values (`id`, `userId`, `title`, `body`).
- **Apache JMeter Load Testing (`JSONPlaceholder_Load_Test_Plan.jmx`):** Executed `10` concurrent virtual users (`5s` ramp-up, `5` loops = **`250` HTTP samples**) with *View Results Tree* and *Summary Report* listeners, achieving **`222.7 ms` mean response time** (`312 ms` p90), **`25.39 req/sec` throughput**, and **`0.00%` error rate**.

---

### 5. Assignment No. 6 — Cypress UI Automation (`SauceDemo`)
- **Architecture:** Node.js + Cypress `13.x` implementing **Page Object Model** (`LoginPage.js`, `InventoryPage.js`, `ProductPage.js`), **Custom Commands** (`cy.login`, `cy.loginAsStandardUser`, `cy.logoutFromSauceDemo`, `cy.navigateToProduct`, `cy.sortProductsBy`, `cy.getByTestId`), and JSON fixtures (`users.json`, `products.json`).
- **Coverage (`15` E2E Test Cases):** Negative login scenarios & error dismissal (`6` tests), valid login & homepage/sidebar validation (`4` tests), and product catalog verification, multi-product detail navigation, image navigation & sorting (`5` tests).

---

### 6. Assignment No. 7 — Selenium WebDriver & TestNG Automation (`SauceDemo`)
- **Architecture:** Java `17` + Selenium WebDriver `4.27.0` (built-in Selenium Manager) + TestNG `7.10.2` + Maven implementing **Page Object Model** (`BasePage`, `LoginPage`, `HomePage`, `ProductDetailsPage`), **Reusable Custom Commands** (`ElementActions.java` with explicit waits, dropdowns, scrolling & attribute assertions), `ThreadLocal<WebDriver>` (`DriverFactory`), `TestListener`, and automatic failure screenshots (`ScreenshotUtils`).
- **Coverage (`15` `@Test` Methods / `17` TestNG Executions):** Negative authentication (`6` tests), valid authentication, `SoftAssert` homepage verification, burger navigation menu & route protection (`4` tests), and `@DataProvider`-driven product page navigation, availability cart toggle & catalog sorting (`7` runs).
