# Requirement Analysis Document: Online Book Store System

**Project:** 10Pearls QA (Manual + Automation) Internship — Requirement Analysis Assignment  
**Domain:** E-Commerce (Online Book Store Platform)  
**Document Version:** 1.0  
**Date:** December 4, 2026  

---

## Table of Contents

1. [Section 1: Requirement Understanding & User Expectations](#section-1-requirement-understanding--user-expectations)
2. [Section 2: Functional Requirements (FR)](#section-2-functional-requirements-fr)
3. [Section 3: Non-Functional Requirements (NFR)](#section-3-non-functional-requirements-nfr)
4. [Section 4: User Stories](#section-4-user-stories)
5. [Section 5: Acceptance Criteria (Gherkin Syntax)](#section-5-acceptance-criteria-gherkin-syntax)
6. [Section 6: Sprint Planning & Requirement Traceability Matrix](#section-6-sprint-planning--requirement-traceability-matrix)

---

## Section 1: Requirement Understanding & User Expectations

### 1.1 Business Goal & Product Overview
The **Online Book Store System** is a web-based e-commerce platform designed to provide readers with a seamless, secure, and intuitive digital book-shopping experience. The primary business objective is to enable customers to discover books effortlessly across genres, inspect comprehensive book details, manage a persistent shopping cart, complete secure online transactions, and track their orders through personalized user accounts.

### 1.2 Target User Personas
| Persona | Description | Core Goals |
| :--- | :--- | :--- |
| **Guest Visitor** | An unauthenticated visitor exploring the bookstore. | Browse featured books, search by title/author/category, view book details, and add items to a session cart prior to signing in. |
| **Registered Customer** | A verified user with an active bookstore account. | Log in securely, maintain a persistent cart across devices, save shipping addresses, purchase books, and view order history. |
| **Store System / Payment Gateway** | Automated platform services and external payment processor. | Validate inventory in real time, authorize payments securely, generate order confirmations, and send transactional notifications. |

### 1.3 User Expectations for an Online Book Shopping Experience
1. **Effortless Discovery:** Users expect organized categories (Fiction, Non-Fiction, Science, Technology, Biography, Children's Books), curated recommendations, and instant search results with tolerance for partial keywords.
2. **Transparent Product Information:** Before purchasing, customers expect accurate details including cover image, author biography, synopsis, ISBN, format (Hardcover, Paperback, eBook), price, customer ratings, and real-time stock availability.
3. **Frictionless Cart Control:** Customers expect immediate visual feedback when adding items, clear subtotal calculations, easy quantity adjustments, and one-click item removal without losing browsing context.
4. **Trustworthy & Fast Checkout:** Users expect transparent pricing (item subtotal, shipping fees, applicable taxes), secure payment handling without exposing sensitive card data, and immediate confirmation upon payment completion.
5. **Self-Service Account Management:** Registered users expect full control over personal profile details, saved delivery addresses, password updates, and real-time order tracking.

### 1.4 Expected Platform Behavior & Key Workflows

#### Workflow 1: User Registration & Authentication
1. A new visitor navigates to the **Sign Up** page and submits their full name, email address, and a strong password.
2. The system validates input formats, checks for duplicate email addresses, hashes the password, creates the account, and logs the user in (or sends verification confirmation).
3. Returning users authenticate via the **Login** page using registered credentials; invalid attempts return clear validation feedback and enforce account lockout after repeated failures.

#### Workflow 2: Book Browsing, Search & Inspection
1. Users land on the homepage displaying featured releases, bestsellers, and category navigation menus.
2. Users either browse by category/price/rating filters or enter a query (title, author, ISBN, or category) in the global search bar.
3. Selecting any book card opens the **Book Details Page**, displaying full metadata, stock status (`In Stock` / `Out of Stock`), and an **Add to Cart** CTA (disabled when out of stock).

#### Workflow 3: Shopping Cart Management
1. Clicking **Add to Cart** increments the cart badge count and stores the selected book and quantity.
2. Within the **Shopping Cart**, users review line items, increment/decrement item quantities within available stock limits, or remove unwanted books.
3. The system dynamically recalculates line totals and the overall cart subtotal on every change.

#### Workflow 4: Checkout, Payment & Order Confirmation
1. Proceeding to **Checkout** prompts unauthenticated users to log in or register while preserving their cart contents.
2. Authenticated users select or enter a valid shipping address, choose a delivery method, and provide payment details via a secure payment gateway.
3. The system verifies stock availability, processes payment authorization, deducts purchased inventory, generates a unique Order ID, displays the **Order Confirmation** screen, and dispatches an email receipt.

#### Workflow 5: Account & Order Management
1. Authenticated users open **My Account** to update profile attributes, manage saved shipping addresses, change passwords, and inspect past orders along with fulfillment statuses (`Pending`, `Processing`, `Shipped`, `Delivered`).

---

## Section 2: Functional Requirements (FR)

| Req ID | Requirement Title | Priority | Actor(s) | Detailed Specification & Business Rules |
| :--- | :--- | :--- | :--- | :--- |
| **FR-01** | **User Registration** | High (Must Have) | Guest Visitor | The system shall allow a guest user to register a new account using Full Name, unique Email Address, and Password (minimum 8 characters, including 1 uppercase letter, 1 number, and 1 special character). Duplicate emails must be rejected with a descriptive error message. |
| **FR-02** | **User Login & Authentication** | High (Must Have) | Registered Customer | The system shall authenticate registered users via Email and Password, establish an authenticated session, and support secure **Logout** and **Forgot Password** reset links. Accounts shall temporarily lock for 15 minutes after 5 consecutive failed login attempts. |
| **FR-03** | **Browse Book Catalog** | High (Must Have) | Guest / Customer | The system shall display a paginated catalog of books (default 12–24 books per page) with sorting options (Price: Low to High, Price: High to Low, Newest Arrivals, Customer Rating) and filtering by Category, Author, Format, and Availability. |
| **FR-04** | **Search Books** | High (Must Have) | Guest / Customer | The system shall provide a keyword search bar supporting case-insensitive partial and exact searches by **Book Title**, **Author Name**, **ISBN**, or **Category**. If no books match, the system shall display a clear *"No books found"* message with search suggestions. |
| **FR-05** | **View Book Details** | High (Must Have) | Guest / Customer | Selecting a book from the catalog or search results shall display its dedicated details page containing Title, Author, Cover Image, ISBN, Publisher, Publication Date, Category, Synopsis, Price, Stock Status, Average Rating, and an **Add to Cart** button. |
| **FR-06** | **Add Books to Shopping Cart** | High (Must Have) | Guest / Customer | The system shall allow users to add in-stock books to the shopping cart and adjust item quantities. Adding an already-present book increments its quantity up to available inventory. Out-of-stock books cannot be added to the cart. |
| **FR-07** | **Update & Remove Cart Items** | High (Must Have) | Guest / Customer | The system shall allow users to modify item quantities or remove individual books (or clear all items) from the shopping cart, immediately recalculating item totals, estimated tax, and cart subtotal. Setting quantity to `0` removes the item. |
| **FR-08** | **Checkout & Payment Processing** | High (Must Have) | Registered Customer | The system shall guide authenticated users through shipping address validation, order summary review, and payment processing (Credit/Debit Card or Digital Wallet). Orders shall only be finalized upon successful payment gateway authorization and stock verification. |
| **FR-09** | **Order Confirmation** | High (Must Have) | Registered Customer | Immediately following successful payment, the system shall display an Order Confirmation page containing a unique **Order ID**, itemized purchase summary, total amount paid, shipping address, and estimated delivery date, and send an automated confirmation email. |
| **FR-10** | **Manage User Account & Order History** | Medium (Should Have) | Registered Customer | The system shall enable authenticated users to view and edit personal profile information, manage saved shipping addresses, update passwords, and view a chronological list of past orders with current delivery statuses and downloadable invoices. |

---

## Section 3: Non-Functional Requirements (NFR)

| NFR ID | Category | Requirement Specification | Target Metric / Acceptance Threshold |
| :--- | :--- | :--- | :--- |
| **NFR-01** | **Performance & Response Time** | Pages, catalog listings, and search queries must respond quickly under normal and peak traffic loads so users do not abandon their shopping sessions. | • Homepage & catalog load time **<= 2.0 seconds** (95th percentile)<br>• Book search results returned within **<= 1.0 second**<br>• Checkout transaction processing **<= 3.0 seconds** |
| **NFR-02** | **Security & Data Privacy** | All sensitive customer data, credentials, and payment transactions must be protected against unauthorized access, interception, and common web vulnerabilities. | • Mandatory **HTTPS / TLS 1.3** encryption in transit<br>• Passwords hashed with **bcrypt / Argon2** (never stored in plain text)<br>• **PCI-DSS** compliant payment tokenization (no raw CVV/PAN storage)<br>• Protection against **OWASP Top 10** (SQLi, XSS, CSRF) |
| **NFR-03** | **Usability & Accessibility** | The interface must be intuitive, responsive across devices, and accessible to users with diverse abilities, minimizing steps from discovery to purchase. | • **WCAG 2.1 Level AA** accessibility compliance (keyboard navigation, alt text on book covers, >= 4.5:1 contrast ratio)<br>• Fully responsive layout across Desktop, Tablet, and Mobile viewports<br>• Guest-to-checkout completion achievable in **<= 4 clicks** |
| **NFR-04** | **Availability & Reliability** | The bookstore platform must remain operational around the clock and ensure transactional integrity during cart and payment operations. | • **99.9% monthly uptime SLA** (excluding scheduled maintenance)<br>• Atomic ACID database transactions preventing double-charging or negative inventory |
| **NFR-05** | **Scalability & Concurrency** | The system architecture must scale horizontally during seasonal book launches, academic semester peaks, and promotional sales. | • Support **5,000+ concurrent active users** and **500+ simultaneous checkouts** with < 10% latency degradation |
| **NFR-06** | **Cross-Browser Compatibility** | All storefront workflows must render and function consistently across modern web browsers. | • Zero critical UI/functional defects on the latest two versions of **Chrome, Firefox, Edge, and Safari** |

---

## Section 4: User Stories

All user stories follow the standard Agile format:  
> **As a** `<user persona>`, **I want** `<goal/action>`, **so that** `<business value/benefit>`.

| Story ID | Linked FR | Priority | Story Points | User Story |
| :--- | :--- | :--- | :---: | :--- |
| **US-01** | FR-01 | Must Have | 3 | **As a** new visitor, **I want** to register an account using my name, email address, and password, **so that** I can save my details and purchase books online. |
| **US-02** | FR-02 | Must Have | 3 | **As a** registered customer, **I want** to log in securely to my account, **so that** I can access my saved cart, shipping addresses, and order history. |
| **US-03** | FR-03 | Must Have | 5 | **As a** book shopper, **I want** to browse the book catalog by category and sort books by price or rating, **so that** I can easily discover books that match my interests and budget. |
| **US-04** | FR-04 | Must Have | 5 | **As a** shopper looking for a specific read, **I want** to search for books by title, author, or category, **so that** I can quickly locate the exact book I want without scrolling through the entire catalog. |
| **US-05** | FR-05 | Must Have | 3 | **As a** potential buyer, **I want** to view comprehensive details of a selected book (synopsis, author, ISBN, price, ratings, and stock status), **so that** I can make an informed purchasing decision. |
| **US-06** | FR-06 | Must Have | 5 | **As a** shopper, **I want** to add one or more books to my shopping cart and adjust their quantities, **so that** I can purchase multiple books in a single order. |
| **US-07** | FR-07 | Must Have | 3 | **As a** shopper reviewing my cart, **I want** to remove unwanted items from my shopping cart, **so that** I only pay for the books I intend to buy and see an updated subtotal immediately. |
| **US-08** | FR-08 | Must Have | 8 | **As a** registered customer, **I want** to enter my shipping address and complete payment securely at checkout, **so that** my chosen books are purchased and shipped to me safely. |
| **US-09** | FR-09 | Must Have | 3 | **As a** customer who just completed a purchase, **I want** to see an on-screen order confirmation and receive an email receipt with my Order ID, **so that** I have proof of purchase and estimated delivery details. |
| **US-10** | FR-10 | Should Have | 5 | **As a** registered customer, **I want** to update my profile details and view my past order statuses in My Account, **so that** I can keep my contact information current and track my deliveries. |

---

## Section 5: Acceptance Criteria (Gherkin Syntax)

Below are structured Behavior-Driven Development (BDD) acceptance criteria written in **Gherkin** (`Given / When / Then`) covering core positive flows as well as negative/validation edge cases. Executable `.feature` files are also organized in the [`features/`](../features/) directory.

### Feature 1: User Registration & Authentication (`features/authentication.feature`)

```gherkin
Feature: User Registration and Authentication
  As a bookstore visitor or returning customer
  I want to create an account and authenticate securely
  So that I can manage my profile and complete book purchases

  Scenario: Successful registration with valid user details
    Given the guest user is on the "Sign Up" page
    When the user enters Full Name "Saleh Khattak", unregistered Email "saleh@example.com", and Password "ReadBooks@2026"
    And the user clicks the "Create Account" button
    Then the system should create the new user account
    And redirect the user to the bookstore homepage with a welcome message "Welcome, Saleh Khattak!"

  Scenario: Registration fails when using an already registered email
    Given an account already exists with the email "saleh@example.com"
    And the guest user is on the "Sign Up" page
    When the user attempts to register with the email "saleh@example.com" and valid password "ReadBooks@2026"
    Then the system should prevent account creation
    And display the validation error "An account with this email address already exists."

  Scenario: Successful user login with valid credentials
    Given a registered customer exists with email "saleh@example.com" and password "ReadBooks@2026"
    And the user is on the "Login" page
    When the user enters email "saleh@example.com" and password "ReadBooks@2026"
    And clicks the "Sign In" button
    Then the system should authenticate the user session
    And display the user's account menu in the navigation header
```

### Feature 2: Book Catalog Browsing, Search & Details (`features/catalog_and_search.feature`)

```gherkin
Feature: Book Catalog Browsing, Search, and Details Inspection
  As an online book shopper
  I want to browse categories, search for books, and inspect book details
  So that I can find and evaluate books before buying

  Scenario: Search for a book by title returns matching results
    Given the user is on the bookstore homepage
    When the user enters "Clean Code" into the search bar and submits the search
    Then the system should display relevant search results containing "Clean Code" by "Robert C. Martin"
    And each result item should show the book cover, title, author, price, and stock availability

  Scenario: Search for a non-existent book displays an empty-state message
    Given the user is on the bookstore homepage
    When the user searches for the book title "NonExistentBookXYZ999"
    Then the system should display the message "No books found matching 'NonExistentBookXYZ999'."
    And suggest browsing popular book categories

  Scenario: Filter catalog by category and view complete book details
    Given the user is viewing the "Software Engineering" category page
    When the user clicks on the book "The Pragmatic Programmer"
    Then the system should navigate to the Book Details page for "The Pragmatic Programmer"
    And display the synopsis, author name, ISBN, price "$42.99", customer rating, stock status "In Stock", and an enabled "Add to Cart" button
```

### Feature 3: Shopping Cart Management (`features/shopping_cart.feature`)

```gherkin
Feature: Shopping Cart Management
  As an online book shopper
  I want to add books, update quantities, and remove items in my shopping cart
  So that I have accurate control over my order before checkout

  Scenario: Add an in-stock book to the shopping cart
    Given the user is on the Book Details page for "Clean Code" priced at "$35.00" with stock status "In Stock"
    When the user selects quantity "2" and clicks the "Add to Cart" button
    Then the header cart badge should update to show "2" items
    And the shopping cart subtotal should display "$70.00"

  Scenario: Remove an item from the shopping cart updates the subtotal
    Given the user's shopping cart contains "Clean Code" ($35.00) and "Refactoring" ($45.00) with a subtotal of "$80.00"
    And the user is on the "Shopping Cart" page
    When the user clicks the "Remove" button next to "Clean Code"
    Then "Clean Code" should be removed from the shopping cart list
    And the cart subtotal should immediately recalculate to "$45.00"
```

### Feature 4: Checkout, Payment & Order Confirmation (`features/checkout_and_orders.feature`)

```gherkin
Feature: Checkout, Secure Payment Processing, and Order Confirmation
  As a registered customer
  I want to complete checkout with valid shipping and payment information
  So that I can purchase books online and receive confirmation

  Scenario: Successful checkout and order confirmation with valid payment details
    Given a logged-in customer has "Clean Code" ($35.00) in their shopping cart
    And the customer navigates to the "Checkout" page
    When the customer enters a valid shipping address "House 12, Sector F-10, Islamabad"
    And enters valid payment card details and clicks "Place Order"
    Then the payment gateway should authorize the transaction
    And the system should redirect to the "Order Confirmation" page displaying a unique Order ID
    And send an order confirmation receipt to the customer's registered email address

  Scenario: Checkout fails gracefully when payment authorization is declined
    Given a logged-in customer is on the "Checkout" page with items in their cart
    When the customer submits declined or expired credit card details and clicks "Place Order"
    Then the system should not create an order or deduct book inventory
    And display the error message "Payment authorization failed. Please verify your payment details or try another method."
    And retain all items inside the customer's shopping cart
```

### Feature 5: User Account & Order History Management (`features/account_management.feature`)

```gherkin
Feature: User Account and Order History Management
  As a registered customer
  I want to manage my profile details and view past orders
  So that I can keep my delivery info accurate and track my book purchases

  Scenario: View past order history and update shipping address
    Given a logged-in customer has previously placed order "#OBS-10042"
    When the customer navigates to "My Account" and selects "Order History"
    Then the system should display order "#OBS-10042" along with its order date, total amount, and current status "Shipped"
```

---

## Section 6: Sprint Planning & Requirement Traceability Matrix

### 6.1 Agile Sprint Overview
- **Methodology:** Agile Scrum  
- **Sprint Duration:** 2 Weeks per Sprint (Total Project Horizon: 2 Sprints / 4 Weeks)  
- **Team Velocity Target:** 20–23 Story Points per Sprint (Total Backlog: 43 Story Points)  
- **QA Approach:** Shift-left manual requirement verification, Gherkin BDD test design during sprint backlog grooming, functional + regression test execution, and NFR validation (performance, security, cross-browser).

### 6.2 Sprint Breakdown

#### Sprint 1: Identity, Catalog Discovery & Book Details (Weeks 1–2)
- **Sprint Goal:** Deliver secure customer onboarding/authentication and full book discovery capabilities (catalog browsing, search, filtering, and book detail pages).
- **Committed Capacity:** 19 Story Points

| Story ID | Deliverable Summary | Linked FR / NFR | Story Points | QA Testing Focus |
| :--- | :--- | :--- | :---: | :--- |
| **US-01** | User Registration & Validation | FR-01, NFR-02 | 3 | Boundary value analysis on passwords, duplicate email checks, password hashing verification. |
| **US-02** | User Login, Logout & Lockout | FR-02, NFR-02 | 3 | Session persistence, invalid credential handling, 5-attempt lockout security test. |
| **US-03** | Browse & Filter Book Catalog | FR-03, NFR-01, NFR-03 | 5 | Pagination, category filtering, multi-criteria sorting, <= 2.0s page load check. |
| **US-04** | Search Books (Title/Author/Category) | FR-04, NFR-01 | 5 | Partial/case-insensitive match, special characters, empty-result handling, <= 1.0s search speed. |
| **US-05** | Book Details Page & Stock Indicator | FR-05, NFR-03 | 3 | Metadata accuracy, WCAG alt-text/contrast check, disabled CTA for out-of-stock titles. |

#### Sprint 2: Shopping Cart, Checkout, Payment & Account Management (Weeks 3–4)
- **Sprint Goal:** Enable end-to-end e-commerce conversion from cart management through secure payment, order confirmation, and post-purchase account tracking.
- **Committed Capacity:** 24 Story Points

| Story ID | Deliverable Summary | Linked FR / NFR | Story Points | QA Testing Focus |
| :--- | :--- | :--- | :---: | :--- |
| **US-06** | Add Books to Cart & Quantity Control | FR-06, NFR-04 | 5 | Stock cap validation, guest-to-authenticated cart merge, dynamic badge updates. |
| **US-07** | Remove Items & Subtotal Recalculation | FR-07, NFR-03 | 3 | Single/all item removal, decimal tax & subtotal precision, zero-quantity edge case. |
| **US-08** | Checkout & Payment Gateway Integration | FR-08, NFR-02, NFR-04, NFR-05 | 8 | Valid/declined payment flows, TLS/PCI tokenization check, atomic stock deduction under concurrency. |
| **US-09** | Order Confirmation & Email Receipt | FR-09, NFR-01 | 3 | Unique Order ID generation, itemized summary accuracy, confirmation email trigger. |
| **US-10** | Account Profile & Order History | FR-10, NFR-06 | 5 | Profile/address CRUD, order status rendering, full end-to-end cross-browser regression suite. |

### 6.3 Definition of Ready (DoR) & Definition of Done (DoD)
- **Definition of Ready (DoR):**
  1. User story is written in standard `As a ... I want ... so that ...` format.
  2. Functional and non-functional dependencies are clearly linked.
  3. Testable Gherkin acceptance criteria (`Given / When / Then`) are reviewed and estimated by QA and Dev.
- **Definition of Done (DoD):**
  1. All Gherkin acceptance scenarios pass in the QA staging environment.
  2. Zero Critical or High severity defects remain open.
  3. Applicable NFR thresholds (page load <= 2s, HTTPS/security checks, responsive Chrome/Firefox/Edge/Safari rendering) are verified.
  4. Regression test suite passes with 100% execution coverage.

### 6.4 Requirement Traceability Matrix (RTM)

| Functional Req ID | Requirement Name | User Story ID | Gherkin Feature File | Scenario Coverage | Target Sprint |
| :--- | :--- | :--- | :--- | :--- | :---: |
| **FR-01** | User Registration | US-01 | `authentication.feature` | Valid registration; Duplicate email rejection | Sprint 1 |
| **FR-02** | User Login & Authentication | US-02 | `authentication.feature` | Valid login session establishment | Sprint 1 |
| **FR-03** | Browse Book Catalog | US-03 | `catalog_and_search.feature` | Category filtering & catalog navigation | Sprint 1 |
| **FR-04** | Search Books | US-04 | `catalog_and_search.feature` | Title search match; No-results empty state | Sprint 1 |
| **FR-05** | View Book Details | US-05 | `catalog_and_search.feature` | Metadata, price, stock & CTA verification | Sprint 1 |
| **FR-06** | Add Books to Shopping Cart | US-06 | `shopping_cart.feature` | Add multiple copies & verify subtotal | Sprint 2 |
| **FR-07** | Remove Items from Cart | US-07 | `shopping_cart.feature` | Remove item & recalculate subtotal | Sprint 2 |
| **FR-08** | Checkout & Payment Processing | US-08 | `checkout_and_orders.feature` | Authorized payment; Declined card handling | Sprint 2 |
| **FR-09** | Order Confirmation | US-09 | `checkout_and_orders.feature` | Unique Order ID & email confirmation | Sprint 2 |
| **FR-10** | Manage User Account & Orders | US-10 | `account_management.feature` | View order history & status tracking | Sprint 2 |
