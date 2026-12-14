# Testworthy Test Execution Report (`TR-OBS-2026-R1`)

**Project:** Online Book Store QA  
**Test Run ID:** `TR-OBS-2026-R1`  
**Build Tested:** `v1.2.0-staging`  
**Execution Date:** December 14, 2026  
**Official PDF Report:** [`Testworthy_Test_Execution_Report.pdf`](Testworthy_Test_Execution_Report.pdf)  
**Testworthy CSV Export:** [`Testworthy_Test_Cases_Export.csv`](Testworthy_Test_Cases_Export.csv)  

---

## 1. Overall Execution Summary

| Metric | Count | Percentage |
| :--- | :---: | :---: |
| **Total Test Cases** | 30 | 100.0% |
| **Passed** | 24 | 80.0% |
| **Failed** | 4 | 13.3% |
| **Blocked** | 2 | 6.7% |
| **Automation Candidates** | 25 | 83.3% |

## 2. Suite-Wise Execution Breakdown

| Testworthy Suite | Total | Pass | Fail | Blocked | Pass Rate |
| :--- | :---: | :---: | :---: | :---: | :---: |
| **TS-01: User Registration & Authentication** | 6 | 5 | 1 | 0 | 83.3% |
| **TS-02: Book Catalog & Search** | 6 | 5 | 1 | 0 | 83.3% |
| **TS-03: Book Details & Inventory** | 2 | 2 | 0 | 0 | 100.0% |
| **TS-04: Shopping Cart Management** | 5 | 5 | 0 | 0 | 100.0% |
| **TS-05: Checkout, Payment & Order Confirmation** | 7 | 4 | 1 | 2 | 57.1% |
| **TS-06: Account Management & NFR Verification** | 4 | 3 | 1 | 0 | 75.0% |
| **Total** | **30** | **24** | **4** | **2** | **80.0%** |

## 3. Complete Test Case Execution Table

| ID | Suite | Req ID | Scenario | Priority | Type | Auto Candidate | Status | Defect |
| :--- | :--- | :--- | :--- | :---: | :---: | :---: | :---: | :---: |
| `TC-OBS-001` | TS-01 | FR-01 | Verify successful user registration with valid mandatory inputs | High | Smoke | Yes | **Pass** | — |
| `TC-OBS-002` | TS-01 | FR-01 | Verify registration fails when using an already registered email address | High | Negative | Yes | **Pass** | — |
| `TC-OBS-003` | TS-01 | FR-01, NFR-02 | Verify password complexity validation rejects weak passwords during sign up | Medium | Negative | Yes | **Pass** | — |
| `TC-OBS-004` | TS-01 | FR-02 | Verify registered user can log in with valid email and password | High | Smoke | Yes | **Pass** | — |
| `TC-OBS-005` | TS-01 | FR-02, NFR-02 | Verify login rejection with invalid password and generic security error message | High | Negative | Yes | **Pass** | — |
| `TC-OBS-006` | TS-01 | FR-02, NFR-02 | Verify temporary account lockout after 5 consecutive failed login attempts | High | Negative | No | **Fail** | BUG-003 |
| `TC-OBS-007` | TS-02 | FR-03 | Verify paginated book catalog loads default books on homepage/catalog page | High | Smoke | Yes | **Pass** | — |
| `TC-OBS-008` | TS-02 | FR-03 | Verify filtering book catalog by category returns only matching category books | Medium | Regression | Yes | **Pass** | — |
| `TC-OBS-009` | TS-02 | FR-03 | Verify sorting book catalog by 'Price: Low to High' orders items accurately | Medium | Regression | Yes | **Fail** | BUG-007 |
| `TC-OBS-010` | TS-02 | FR-04 | Verify keyword search by exact book title returns matching book | High | Smoke | Yes | **Pass** | — |
| `TC-OBS-011` | TS-02 | FR-04 | Verify case-insensitive partial search by author name returns all books by author | Medium | Regression | Yes | **Pass** | — |
| `TC-OBS-012` | TS-02 | FR-04 | Verify searching for a non-existent book displays user-friendly empty state | Medium | Negative | Yes | **Pass** | — |
| `TC-OBS-013` | TS-03 | FR-05 | Verify Book Details page displays complete metadata for selected book | High | Smoke | Yes | **Pass** | — |
| `TC-OBS-014` | TS-03 | FR-05, FR-06 | Verify 'Add to Cart' button is disabled for Out-of-Stock books | High | Negative | Yes | **Pass** | — |
| `TC-OBS-015` | TS-04 | FR-06 | Verify adding an in-stock book updates cart badge and cart subtotal | High | Smoke | Yes | **Pass** | — |
| `TC-OBS-016` | TS-04 | FR-06 | Verify adding same book again increments existing line-item quantity instead of duplicating row | Medium | Regression | Yes | **Pass** | — |
| `TC-OBS-017` | TS-04 | FR-06 | Verify system prevents increasing item quantity beyond available inventory | Medium | Negative | Yes | **Pass** | — |
| `TC-OBS-018` | TS-04 | FR-07 | Verify removing an item from multi-item shopping cart recalculates subtotal immediately | High | Regression | Yes | **Pass** | — |
| `TC-OBS-019` | TS-04 | FR-07 | Verify guest cart items persist and merge after user logs in at checkout | Medium | Regression | No | **Pass** | — |
| `TC-OBS-020` | TS-05 | FR-08 | Verify unauthenticated user attempting checkout is redirected to Login page | High | Regression | Yes | **Pass** | — |
| `TC-OBS-021` | TS-05 | FR-08 | Verify checkout validation blocks submission when required shipping address fields are empty | Medium | Negative | Yes | **Pass** | — |
| `TC-OBS-022` | TS-05 | FR-08, FR-09 | Verify successful checkout and Order ID generation with valid credit card payment | High | Smoke | Yes | **Pass** | — |
| `TC-OBS-023` | TS-05 | FR-08 | Verify checkout handles declined/expired credit card without deducting inventory | High | Negative | Yes | **Pass** | — |
| `TC-OBS-024` | TS-05 | FR-08 | Verify preventing duplicate order charge on rapid double-click of 'Place Order' button | High | Negative | No | **Fail** | BUG-012 |
| `TC-OBS-025` | TS-05 | FR-09 | Verify automated Order Confirmation email receipt is delivered after purchase | Medium | Regression | No | **Blocked** | BUG-014 |
| `TC-OBS-026` | TS-05 | FR-09, FR-10 | Verify downloading PDF invoice from Order Confirmation / Order History | Low | Regression | No | **Blocked** | BUG-014 |
| `TC-OBS-027` | TS-06 | FR-10 | Verify logged-in customer can view past orders and fulfillment status in Order History | Medium | Regression | Yes | **Pass** | — |
| `TC-OBS-028` | TS-06 | FR-10 | Verify updating user profile phone number and default shipping address persists | Medium | Regression | Yes | **Fail** | BUG-016 |
| `TC-OBS-029` | TS-06 | NFR-01 | Verify Homepage load time (<=2.0s) and Search response latency (<=1.0s) | High | Smoke | Yes | **Pass** | — |
| `TC-OBS-030` | TS-06 | NFR-02 | Verify HTTPS enforcement and XSS input sanitization on search and form inputs | High | Negative | Yes | **Pass** | — |

---

## 4. Failed & Blocked Test Cases Analysis

1. **`TC-OBS-006` (Failed — `BUG-003`):** Account did not lock after 5 consecutive failed login attempts, violating brute-force protection requirement `FR-02` / `NFR-02`.
2. **`TC-OBS-009` (Failed — `BUG-007`):** Sorting catalog by *Price: Low to High* sorted prices alphabetically as strings (`$105.00` listed before `$19.99`).
3. **`TC-OBS-024` (Failed — `BUG-012`):** Rapid double-click on *Place Order* submitted two concurrent payment transactions and created duplicate orders.
4. **`TC-OBS-028` (Failed — `BUG-016`):** Saving a phone number containing `+` (e.g., `+92-300-1234567`) triggered an unhandled `HTTP 500` server error.
5. **`TC-OBS-025` & `TC-OBS-026` (Blocked — `BUG-014`):** Staging SMTP & invoice worker returned `HTTP 503`, blocking automated email receipt and PDF invoice verification.
