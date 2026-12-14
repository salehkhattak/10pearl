# High-Level Master Test Plan — Online Book Store System

**Document ID:** `TP-OBS-2026-V1.0`  
**Test Management Tool:** Testworthy (`Project: Online Book Store QA` | `Run: TR-OBS-2026-R1`)  
**Target Build:** `v1.2.0-staging`  
**Word Deliverable:** [`Online_Book_Store_Test_Plan.docx`](Online_Book_Store_Test_Plan.docx)  

---

## 1. Introduction
This High-Level Test Plan defines the manual testing strategy, test scope, environment setup, classification taxonomy, Testworthy suite structure, entry/exit criteria, risks, and deliverables for verifying the **Online Book Store System**. It validates Functional Requirements (`FR-01`–`FR-10`) and Non-Functional Requirements (`NFR-01`–`NFR-06`) defined in Assignment 1.

## 2. Scope of Testing
### 2.1 In-Scope Functional & Non-Functional Areas
- **User Registration & Authentication (`FR-01`, `FR-02`, `NFR-02`):** Sign-up validation, duplicate email rejection, password complexity, login session management, and 5-attempt brute-force lockout.
- **Book Catalog Browsing (`FR-03`, `NFR-01`, `NFR-03`):** Pagination, category filtering, price/rating sorting, and `<= 2.0s` load time.
- **Book Search (`FR-04`, `NFR-01`):** Exact and partial case-insensitive search by Title, Author, ISBN, or Category, empty-state messaging, and `<= 1.0s` search response.
- **Book Details & Stock Status (`FR-05`):** Metadata accuracy, ratings, and disabled `Add to Cart` CTA when out of stock.
- **Shopping Cart (`FR-06`, `FR-07`):** Adding items, stock-limit enforcement, removing items, real-time subtotal calculation, and guest-to-authenticated cart merge.
- **Checkout & Order Confirmation (`FR-08`, `FR-09`, `NFR-02`, `NFR-04`):** Auth enforcement, shipping form validation, valid/declined payment gateway flows, double-submit protection, unique Order ID, and confirmation email.
- **Account Management & Security (`FR-10`, `NFR-02`, `NFR-06`):** Order history tracking, profile updates, HTTPS enforcement, and XSS sanitization.

### 2.2 Out-of-Scope
- Internal banking ledger settlement beyond the payment gateway authorization response.
- Third-party physical courier logistics APIs.
- Distributed load testing above 5,000 virtual users.

## 3. Testing Objectives
1. Verify 100% of refined functional requirements through positive, negative, and boundary test cases.
2. Organize logical, reusable test suites in **Testworthy** and track execution status transparently.
3. Classify every test case across **Smoke**, **Regression**, **Negative**, and **Automation Candidate** dimensions.
4. Detect and document high-priority functional, security, and validation defects prior to production release.

## 4. Test Environment
| Component | Specification |
| :--- | :--- |
| **Staging URL** | `https://staging-bookstore.example.com` (`v1.2.0-staging`) |
| **Test Management Tool** | Testworthy (`Online Book Store QA`) |
| **OS & Browsers** | Windows 11 / macOS Sonoma — Chrome 131, Firefox 133, Edge 131, Safari 17 |
| **Mobile Viewports** | iPhone 14 Pro (`390x844`), iPad Air (`820x1180`) |
| **Test Data** | 150 seeded books (in-stock & 0-stock items), dedicated test accounts, sandbox test cards |

## 5. Testing Types & Classification
- **Smoke Testing (8 Cases):** Critical build-verification paths (Sign Up, Login, Catalog Load, Search, Book Details, Add to Cart, Valid Checkout, Load Time SLA).
- **Regression Testing (11 Cases):** Comprehensive functional checks on sorting, filtering, cart updates, guest cart merge, order history, and profile edits.
- **Negative Testing (11 Cases):** Duplicate email, weak password, invalid credentials, lockout policy, out-of-stock handling, stock overflow, declined card, rapid double-submit, and XSS injection.
- **Automation Candidates (25 of 30 Cases):** Deterministic, high-frequency scenarios tagged for UI/API automation.

## 6. Test Suite Structure in Testworthy
| Suite ID | Testworthy Suite Name | Case Range | Total Cases |
| :--- | :--- | :--- | :---: |
| **TS-01** | User Registration & Authentication | `TC-OBS-001` – `TC-OBS-006` | 6 |
| **TS-02** | Book Catalog & Search | `TC-OBS-007` – `TC-OBS-012` | 6 |
| **TS-03** | Book Details & Inventory | `TC-OBS-013` – `TC-OBS-014` | 2 |
| **TS-04** | Shopping Cart Management | `TC-OBS-015` – `TC-OBS-019` | 5 |
| **TS-05** | Checkout, Payment & Order Confirmation | `TC-OBS-020` – `TC-OBS-026` | 7 |
| **TS-06** | Account Management & NFR Verification | `TC-OBS-027` – `TC-OBS-030` | 4 |

## 7. Entry and Exit Criteria
- **Entry Criteria:** Staging `v1.2.0` deployed over HTTPS; test catalog and sandbox gateway active; all 30 test cases reviewed and organized into Testworthy suites.
- **Exit Criteria:** 100% of unblocked test cases executed; >=95% Smoke pass rate; all Critical/High failures logged with reproducible bug reports; Testworthy CSV export and Execution Report published.

## 8. Risks and Assumptions
- **Risk — Staging Email/SMTP Outage:** May block confirmation email & invoice tests (`Mitigation:` log infrastructure defect `BUG-014` and mark dependent cases `Blocked`).
- **Risk — Payment Sandbox Timeouts:** May cause intermittent checkout failures (`Mitigation:` use deterministic gateway test cards).
- **Assumption:** Requirement baseline v1.0 remains frozen during Test Run `TR-OBS-2026-R1`.

## 9. Test Deliverables
1. **High-Level Test Plan:** [`Online_Book_Store_Test_Plan.docx`](Online_Book_Store_Test_Plan.docx) & [`Test_Plan_Document.md`](Test_Plan_Document.md)
2. **Testworthy CSV Export:** [`Testworthy_Test_Cases_Export.csv`](Testworthy_Test_Cases_Export.csv) & [`Test_Cases_Catalog.md`](Test_Cases_Catalog.md)
3. **Test Execution Report:** [`Testworthy_Test_Execution_Report.pdf`](Testworthy_Test_Execution_Report.pdf) & [`Test_Execution_Report.md`](Test_Execution_Report.md)
