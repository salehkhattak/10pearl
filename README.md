# 10Pearls QA (Manual + Automation) Internship — Projects Repository

**Intern:** Saleh Khattak  
**Domain:** E-Commerce Web Application (**Online Book Store System**)  
**Repository:** `https://github.com/salehkhattak/10pearl`  

This repository contains the complete deliverables for the **10Pearls QA (Manual + Automation) Internship** assignments, covering **Requirement Analysis & BDD Gherkin**, **Test Planning & Testworthy Test Management/Execution**, and **Exploratory Bug Reporting & Release Notes**.

---

## Quick Navigation & Submission Index

| Assignment | Core Deliverables | Direct File Links |
| :--- | :--- | :--- |
| **Assignment No. 1**<br>*Requirement Analysis* | Requirement Understanding, Functional & Non-Functional Requirements, User Stories, Gherkin Acceptance Criteria & Sprint Planning | • [Word Submission (`.docx`)](Online_Book_Store_Requirement_Analysis.docx)<br>• [Full Requirement Analysis & Sprint Plan (`.md`)](docs/Requirement_Analysis_Document.md)<br>• [BDD Gherkin Feature Files (`features/`)](features/) |
| **Assignment No. 2**<br>*Test Plan & Test Cases* | High-Level Test Plan, 30 Classified Testworthy Test Cases (`CSV` Export), and Testworthy Test Execution Report (`PDF`) | • [High-Level Test Plan (`.docx`)](Assignment_02_Test_Plan_and_Test_Cases/Online_Book_Store_Test_Plan.docx) \| [Markdown](Assignment_02_Test_Plan_and_Test_Cases/Test_Plan_Document.md)<br>• [Testworthy Test Cases Export (`.csv`)](Assignment_02_Test_Plan_and_Test_Cases/Testworthy_Test_Cases_Export.csv) \| [Catalog](Assignment_02_Test_Plan_and_Test_Cases/Test_Cases_Catalog.md)<br>• [Testworthy Execution Report (`.pdf`)](Assignment_02_Test_Plan_and_Test_Cases/Testworthy_Test_Execution_Report.pdf) \| [Markdown](Assignment_02_Test_Plan_and_Test_Cases/Test_Execution_Report.md) |
| **Assignment No. 3**<br>*Bug Reporting* | 20 Categorized Bug Reports (Functional, UI/Visual, Validation, Usability) + Release Notes in Multi-Sheet Excel Workbook | • [Bug Reports & Release Notes (`.xlsx`)](Assignment_03_Bug_Reporting/Bug_Reports_and_Release_Notes.xlsx)<br>• [Markdown Preview (`.md`)](Assignment_03_Bug_Reporting/Bug_Reports_and_Release_Notes.md) |

---

## Repository Directory Structure

```text
10pearl_internship/
├── README.md                                                     # Master portfolio index for Assignments 1, 2 & 3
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
│   ├── Online_Book_Store_Test_Plan.docx                          # High-Level Master Test Plan (Word)
│   ├── Test_Plan_Document.md                                     # High-Level Master Test Plan (Markdown)
│   ├── Testworthy_Test_Cases_Export.csv                          # 30 Test Cases exported in Testworthy CSV format
│   ├── Test_Cases_Catalog.md                                     # Step-by-step readable Test Case catalog
│   ├── Testworthy_Test_Execution_Report.pdf                      # Visual Testworthy Execution Report with charts (PDF)
│   └── Test_Execution_Report.md                                  # Test Execution Summary & Failure Analysis (Markdown)
│
└── Assignment_03_Bug_Reporting/                                  # [Assignment 3] Exploratory Bug Reports & Release Notes
    ├── Bug_Reports_and_Release_Notes.xlsx                        # Multi-sheet Excel file (Sheet 1: Bug Reports, Sheet 2: Release Notes)
    └── Bug_Reports_and_Release_Notes.md                          # Browser-readable mirror of all 20 defects & Release Notes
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
- **Testworthy Suite Hierarchy (30 Test Cases: `TC-OBS-001` – `TC-OBS-030`):**
  - `TS-01`: User Registration & Authentication (6 cases)
  - `TS-02`: Book Catalog & Search (6 cases)
  - `TS-03`: Book Details & Inventory (2 cases)
  - `TS-04`: Shopping Cart Management (5 cases)
  - `TS-05`: Checkout, Payment & Order Confirmation (7 cases)
  - `TS-06`: Account Management & NFR Verification (4 cases)
- **Classification Coverage:** `8 Smoke` | `11 Regression` | `11 Negative` | `25 Automation Candidates (83.3%)`
- **Test Run `TR-OBS-2026-R1` Execution Summary:**
  - **Passed:** `24 / 30` (`80.0%`) — `100%` Smoke Pass Rate (`8/8`)
  - **Failed:** `4 / 30` (`13.3%`) — Linked to `BUG-003`, `BUG-007`, `BUG-012`, `BUG-016`
  - **Blocked:** `2 / 30` (`6.7%`) — Blocked by staging SMTP/invoice `HTTP 503` outage (`BUG-014`)

---

### 3. Assignment No. 3 — Bug Reporting & Release Notes
- **Multi-Sheet Excel Workbook (`Bug_Reports_and_Release_Notes.xlsx`):**
  - **Worksheet 1 (`Bug Reports`):** 20 structured defects (`BUG-001` – `BUG-020`) documenting *Bug ID, Category, Module, Title/Summary, Description, Steps to Reproduce, Expected Result, Actual Result, Severity, Priority, Environment,* and *Status*.
  - **Worksheet 2 (`Release Notes`):** Executive defect distribution metrics, Critical/High release blockers, major functional issues, and QA Go/No-Go release recommendation.
- **Defect Breakdown (20 Total):**
  - **By Severity:** `2 Critical`, `4 High`, `9 Medium`, `5 Low`
  - **By Defect Category:** `9 Functional`, `5 Validation`, `3 UI / Visual`, `3 Usability`
