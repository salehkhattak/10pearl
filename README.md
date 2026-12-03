# Online Book Store — QA Requirement Analysis Assignment

**Program:** 10Pearls QA (Manual + Automation) Internship  
**Assignment:** Requirement Analysis, User Stories, Gherkin Acceptance Criteria & Sprint Planning  
**System Under Analysis:** Online Book Store E-Commerce Platform  

---

## Repository Structure

```text
10pearl_internship/
├── README.md                                          # Executive summary & full assignment overview
├── Online_Book_Store_Requirement_Analysis.docx        # Formatted Word document for portal submission
├── docs/
│   └── Requirement_Analysis_Document.md               # Complete Requirement Analysis & Sprint Planning specification
└── features/                                          # Executable BDD Gherkin (.feature) files
    ├── authentication.feature                         # Registration & Login scenarios
    ├── catalog_and_search.feature                     # Browsing, Search & Book Details scenarios
    ├── shopping_cart.feature                          # Add/Update/Remove Cart scenarios
    ├── checkout_and_orders.feature                    # Checkout, Payment & Order Confirmation scenarios
    └── account_management.feature                     # Account Profile & Order History scenarios
```

---

## 1. Requirement Understanding & User Expectations (Task S1)

The **Online Book Store System** enables readers to seamlessly discover, evaluate, and purchase books online while managing their personal accounts and order history.

### Core User Expectations
- **Intuitive Book Discovery:** Browse categorized catalogs (Fiction, Software Engineering, Science, Biography, etc.) and filter/sort by price, popularity, or release date.
- **Fast & Accurate Search:** Search books by **title**, **author**, **ISBN**, or **category** with instant results and clear empty-state guidance when no matches exist.
- **Informative Book Details:** Inspect cover art, synopsis, author details, ISBN, format, customer ratings, price, and real-time stock status (`In Stock` / `Out of Stock`).
- **Effortless Shopping Cart:** Add books, update quantities within stock limits, remove items, and view real-time subtotal calculations.
- **Secure Checkout & Confirmation:** Complete payment over encrypted channels, receive an immediate Order Confirmation with a unique Order ID, and track delivery status from **My Account**.

---

## 2. Functional Requirements Summary (Task S2)

| ID | Requirement | Description | Priority |
| :--- | :--- | :--- | :--- |
| **FR-01** | User Registration | Register new accounts with Full Name, unique Email, and strong Password validation. | Must Have |
| **FR-02** | User Login & Authentication | Authenticate users securely, manage sessions, support password reset, and lock after 5 failed attempts. | Must Have |
| **FR-03** | Browse Book Catalog | Paginated catalog with category filters and sorting (Price, Newest, Rating). | Must Have |
| **FR-04** | Search Books | Case-insensitive keyword search across Title, Author, ISBN, and Category. | Must Have |
| **FR-05** | View Book Details | Display complete book metadata, pricing, ratings, and real-time inventory availability. | Must Have |
| **FR-06** | Add Books to Shopping Cart | Add in-stock books to cart, prevent out-of-stock additions, and cap quantities at available stock. | Must Have |
| **FR-07** | Remove Items from Cart | Remove individual or all items and dynamically recalculate cart subtotals and taxes. | Must Have |
| **FR-08** | Checkout & Payment Processing | Validate shipping details and authorize payment via PCI-DSS compliant gateway before deducting inventory. | Must Have |
| **FR-09** | Order Confirmation | Generate a unique Order ID, display itemized receipt on screen, and send confirmation email. | Must Have |
| **FR-10** | Manage User Account | Update profile info, manage shipping addresses, and view historical order statuses. | Should Have |

---

## 3. Non-Functional Requirements Summary (Task S3)

| ID | Quality Attribute | Target Acceptance Criteria |
| :--- | :--- | :--- |
| **NFR-01** | **Performance** | Page loads **<= 2.0s** (P95); Search queries **<= 1.0s**; Checkout processing **<= 3.0s**. |
| **NFR-02** | **Security** | Mandatory **TLS 1.3 / HTTPS**, **bcrypt/Argon2** password hashing, **PCI-DSS** payment tokenization, and **OWASP Top 10** protection. |
| **NFR-03** | **Usability & Accessibility** | **WCAG 2.1 Level AA** compliance, responsive mobile/tablet/desktop UI, and <= 4 clicks from product page to checkout. |
| **NFR-04** | **Availability & Reliability** | **99.9% monthly uptime SLA** and ACID-compliant atomic order/inventory transactions. |
| **NFR-05** | **Scalability** | Support **5,000+ concurrent users** and **500+ simultaneous checkouts** during peak sales. |
| **NFR-06** | **Compatibility** | Consistent rendering across the latest two versions of Chrome, Firefox, Edge, and Safari. |

---

## 4. User Stories (Task S4)

1. **US-01 (Registration):** *As a new visitor, I want to register an account using my name, email address, and password, so that I can save my details and purchase books online.*
2. **US-02 (Login):** *As a registered customer, I want to log in securely to my account, so that I can access my saved cart, shipping addresses, and order history.*
3. **US-03 (Browse Catalog):** *As a book shopper, I want to browse the book catalog by category and sort books by price or rating, so that I can easily discover books that match my interests and budget.*
4. **US-04 (Search Books):** *As a shopper looking for a specific read, I want to search for books by title, author, or category, so that I can quickly locate the exact book I want without scrolling through the entire catalog.*
5. **US-05 (View Details):** *As a potential buyer, I want to view comprehensive details of a selected book (synopsis, author, ISBN, price, ratings, and stock status), so that I can make an informed purchasing decision.*
6. **US-06 (Add to Cart):** *As a shopper, I want to add one or more books to my shopping cart and adjust their quantities, so that I can purchase multiple books in a single order.*
7. **US-07 (Remove from Cart):** *As a shopper reviewing my cart, I want to remove unwanted items from my shopping cart, so that I only pay for the books I intend to buy and see an updated subtotal immediately.*
8. **US-08 (Checkout & Payment):** *As a registered customer, I want to enter my shipping address and complete payment securely at checkout, so that my chosen books are purchased and shipped to me safely.*
9. **US-09 (Order Confirmation):** *As a customer who just completed a purchase, I want to see an on-screen order confirmation and receive an email receipt with my Order ID, so that I have proof of purchase and estimated delivery details.*
10. **US-10 (Account Management):** *As a registered customer, I want to update my profile details and view my past order statuses in My Account, so that I can keep my contact information current and track my deliveries.*

---

## 5. Sample Gherkin Acceptance Criteria (Task S5)

> Full Gherkin scenarios (10 testable positive & negative scenarios) are documented in [`docs/Requirement_Analysis_Document.md`](docs/Requirement_Analysis_Document.md) and modularized under [`features/`](features/).

```gherkin
Feature: Book Search and Shopping Cart Checkout

  Scenario: Search for a book by title returns matching results
    Given the user is on the bookstore homepage
    When the user enters "Clean Code" into the search bar and submits the search
    Then the system should display relevant search results containing "Clean Code" by "Robert C. Martin"
    And each result item should show the book cover, title, author, price, and stock availability

  Scenario: Add an in-stock book to the shopping cart
    Given the user is on the Book Details page for "Clean Code" priced at "$35.00" with stock status "In Stock"
    When the user selects quantity "2" and clicks the "Add to Cart" button
    Then the header cart badge should update to show "2" items
    And the shopping cart subtotal should display "$70.00"

  Scenario: Successful checkout and order confirmation with valid payment details
    Given a logged-in customer has "Clean Code" ($35.00) in their shopping cart
    And the customer navigates to the "Checkout" page
    When the customer enters a valid shipping address "House 12, Sector F-10, Islamabad"
    And enters valid payment card details and clicks "Place Order"
    Then the payment gateway should authorize the transaction
    And the system should redirect to the "Order Confirmation" page displaying a unique Order ID
    And send an order confirmation receipt to the customer's registered email address
```

---

## 6. Agile Sprint Plan Overview

| Sprint | Duration | Stories Covered | Story Points | Primary QA Deliverables |
| :--- | :---: | :--- | :---: | :--- |
| **Sprint 1** | Weeks 1–2 | US-01, US-02, US-03, US-04, US-05 | 19 SP | Auth security tests, catalog filter/search test cases, response-time benchmark (<= 2.0s) |
| **Sprint 2** | Weeks 3–4 | US-06, US-07, US-08, US-09, US-10 | 24 SP | Cart & payment gateway E2E tests, negative card decline tests, cross-browser regression |

---

## Deliverables Included
- **Full Requirement Analysis & Sprint Plan (Markdown):** [`docs/Requirement_Analysis_Document.md`](docs/Requirement_Analysis_Document.md)
- **Word Document Submission (`.docx`):** [`Online_Book_Store_Requirement_Analysis.docx`](Online_Book_Store_Requirement_Analysis.docx)
- **BDD Gherkin Feature Suite:** [`features/`](features/)
