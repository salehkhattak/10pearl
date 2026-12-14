# Assignment No. 3 — Bug Reporting & Release Notes

**Application Explored:** Online Book Store Staging Web Application (`Build v1.2.0-staging`)  
**Primary Excel Submission:** [`Bug_Reports_and_Release_Notes.xlsx`](Bug_Reports_and_Release_Notes.xlsx) *(Contains two formatted worksheets: `Bug Reports` and `Release Notes`)*  

---

## 1. Release Notes Summary (Build `v1.2.0-staging`)

### 1.1 Defect Metrics Overview
- **Total Bugs Reported:** **20**
- **By Severity:**
  - **Critical:** 2 (`BUG-008`, `BUG-012`)
  - **High:** 4 (`BUG-001`, `BUG-003`, `BUG-014`, `BUG-016`)
  - **Medium:** 9 (`BUG-002`, `BUG-004`, `BUG-005`, `BUG-006`, `BUG-007`, `BUG-009`, `BUG-013`, `BUG-018`, `BUG-019`)
  - **Low:** 5 (`BUG-010`, `BUG-011`, `BUG-015`, `BUG-017`, `BUG-020`)
- **By Defect Category:**
  - **Functional Bugs:** 9
  - **Validation Bugs:** 5
  - **UI / Visual Bugs:** 3 (covering mobile overlap, misaligned card CTAs, typography inconsistency, and tablet overflow)
  - **Usability Issues:** 3

### 1.2 Critical & High Severity Issues (Release Blockers)
1. **`BUG-008` (Critical / P1):** Shopping Cart quantity field accepts negative numbers (`-2`), calculating a negative order subtotal (`-$90.00`).
2. **`BUG-012` (Critical / P1):** Rapidly double-clicking *Place Order* submits two concurrent payment charges and creates duplicate orders.
3. **`BUG-001` (High / P1):** *Forgot Password?* link on Login page redirects to an `HTTP 404` broken route.
4. **`BUG-003` (High / P1):** Missing brute-force protection — account does not lock after 5 consecutive failed login attempts.
5. **`BUG-014` (High / P1):** Order Confirmation email service and *Download Invoice (PDF)* fail with `HTTP 503 Service Unavailable`.
6. **`BUG-016` (High / P2):** Saving international `+` prefix in Account Profile phone field triggers an unhandled `HTTP 500` server error.

### 1.3 Major Functional Problems
- **Checkout & Cart Integrity:** Duplicate order billing on double-submit (`BUG-012`), negative quantity corruption (`BUG-008`), and unresponsive *Apply Coupon* button (`BUG-005`).
- **Authentication & Recovery:** Broken password recovery route (`BUG-001`) and missing account lockout (`BUG-003`).
- **Discovery, Navigation & Sorting:** Lexicographical string price sorting (`$105.00` shown before `$19.99` in `BUG-007`), global search ignoring active category filter (`BUG-006`), and unescaped apostrophe breaking *Children's Books* navigation (`BUG-004`).

### 1.4 Overall System Quality Observations
While core happy-path browsing, exact title searching, positive-quantity cart additions, and single-click card checkout perform reliably within the `<= 2.0s` target, defensive validation, payment button idempotency, responsive mobile card layout, and error-message clarity require remediation. **QA Recommendation:** **Hold Production Release** until the 2 Critical and 4 High severity issues are resolved and verified.

---

## 2. Complete Bug Reports Log (`BUG-001` – `BUG-020`)

| Bug ID | Category | Module | Title / Summary | Severity | Priority | Status |
| :--- | :--- | :--- | :--- | :---: | :---: | :---: |
| `BUG-001` | Functional | Authentication / Links | 'Forgot Password?' link on Login page navigates to an HTTP 404 Not Found error page | **High** | P1 - High | Open |
| `BUG-002` | Validation | Registration Form | Sign Up form accepts invalid email addresses missing a domain extension (e.g., 'user@domain') | **Medium** | P2 - Medium | Open |
| `BUG-003` | Functional | Authentication / Security | User account is not locked after 5 consecutive failed login attempts | **High** | P1 - High | Open |
| `BUG-004` | Functional | Navigation | Top navigation 'Children's Books' category menu link fails to respond due to unescaped apostrophe in JS handler | **Medium** | P2 - Medium | Open |
| `BUG-005` | Functional | Shopping Cart / Buttons | 'Apply Coupon' button on Shopping Cart page is completely unresponsive on click | **Medium** | P2 - Medium | Open |
| `BUG-006` | Functional | Search Functionality | Global book search ignores active Category filter and returns unrelated books from all categories | **Medium** | P2 - Medium | Open |
| `BUG-007` | Functional | Catalog Sorting | Sorting catalog by 'Price: Low to High' sorts prices alphabetically as strings ($105.00 appears before $19.99) | **Medium** | P2 - Medium | Open |
| `BUG-008` | Validation | Shopping Cart / Input Validation | Cart quantity input field accepts negative numbers (e.g., '-2'), resulting in a negative cart subtotal | **Critical** | P1 - High | Open |
| `BUG-009` | Validation | Checkout Form | Checkout Postal/ZIP Code and Phone fields accept alphabetic characters and special symbols without validation | **Medium** | P2 - Medium | Open |
| `BUG-010` | Validation | Checkout Payment Form | Credit Card Expiry Date input lacks client-side validation for past dates, missing inline error message | **Low** | P3 - Low | Open |
| `BUG-011` | Validation | Contact / Review Form | Book Review submission form allows empty/whitespace-only reviews without displaying required-field warning | **Low** | P3 - Low | Open |
| `BUG-012` | Functional | Checkout / Payment Button | Rapidly double-clicking 'Place Order' submits two concurrent transactions and creates duplicate orders | **Critical** | P1 - High | Open |
| `BUG-013` | UI / Visual | Catalog Page Layout (Mobile) | Long book titles overlap with price badge and 'In Stock' pill on mobile viewport (390x844) | **Medium** | P2 - Medium | Open |
| `BUG-014` | Functional | Order Confirmation / Email & Links | Order Confirmation email service and 'Download Invoice (PDF)' link fail with HTTP 503 Service Unavailable | **High** | P1 - High | Open |
| `BUG-015` | UI / Visual | Catalog Cards Alignment | 'Add to Cart' buttons are vertically misaligned across book cards in the same grid row | **Low** | P3 - Low | Open |
| `BUG-016` | Functional | Account Profile Form | Saving international phone prefix '+' in My Account Profile triggers unhandled HTTP 500 error | **High** | P2 - Medium | Open |
| `BUG-017` | UI / Visual | Header / Footer Styling | Inconsistent typography, button styling, and overflowing footer newsletter box on tablet viewport (768px) | **Low** | P3 - Low | Open |
| `BUG-018` | Usability | Catalog Navigation & State | Clicking browser 'Back' from Book Details loses catalog scroll position, pagination page, and active filters | **Medium** | P2 - Medium | Open |
| `BUG-019` | Usability | Error Messages / Login | Submitting Login form when session token expires displays cryptic technical code 'ERR_AUTH_TOKEN_5002' instead of clear message | **Medium** | P2 - Medium | Open |
| `BUG-020` | Usability | Shopping Cart UX | 'Clear Entire Cart' button immediately deletes all cart items without confirmation dialog or Undo option | **Low** | P3 - Low | Open |

---

## 3. Detailed Defect Specifications

### `BUG-001`: 'Forgot Password?' link on Login page navigates to an HTTP 404 Not Found error page
- **Category:** Functional | **Module:** Authentication / Links
- **Severity:** **High** | **Priority:** `P1 - High` | **Status:** `Open`
- **Environment:** Windows 11 Pro | Chrome 131.0 (1920x1080) | Build v1.2.0-staging
- **Description:** Users who forget their credentials cannot initiate password recovery because the 'Forgot Password?' hyperlink points to a broken route (/auth/reset-pass instead of /auth/forgot-password).
- **Steps to Reproduce:**<br>1. Navigate to the Online Book Store Login page (/login).<br>2. Locate the 'Forgot Password?' link below the Password input field.<br>3. Click on 'Forgot Password?'.
- **Expected Result:** System should navigate to the Password Recovery page where the user can enter their registered email.
- **Actual Result:** Browser redirects to /auth/reset-pass and renders an HTTP 404 Page Not Found screen.

### `BUG-002`: Sign Up form accepts invalid email addresses missing a domain extension (e.g., 'user@domain')
- **Category:** Validation | **Module:** Registration Form
- **Severity:** **Medium** | **Priority:** `P2 - Medium` | **Status:** `Open`
- **Environment:** Windows 11 Pro | Chrome 131.0 (1920x1080) | Build v1.2.0-staging
- **Description:** Client-side and server-side email regex validation on the Registration form fails to verify a valid Top-Level Domain (TLD), allowing malformed accounts that cannot receive order receipts.
- **Steps to Reproduce:**<br>1. Open the Sign Up page (/register).<br>2. Enter Full Name 'Test Reader'.<br>3. Enter invalid Email 'reader@bookstore' (no .com/.org TLD).<br>4. Enter valid Password 'ReadBooks@2026' and click 'Create Account'.
- **Expected Result:** Form submission should be blocked with inline validation message: 'Please enter a valid email address (e.g., name@example.com).'
- **Actual Result:** Account is created without any validation error using the malformed email 'reader@bookstore'.

### `BUG-003`: User account is not locked after 5 consecutive failed login attempts
- **Category:** Functional | **Module:** Authentication / Security
- **Severity:** **High** | **Priority:** `P1 - High` | **Status:** `Open`
- **Environment:** Windows 11 | Chrome 131 & Firefox 133 | Build v1.2.0-staging
- **Description:** Per security requirement FR-02/NFR-02, accounts must lock temporarily for 15 minutes after 5 consecutive invalid password attempts. Currently unlimited rapid attempts are permitted.
- **Steps to Reproduce:**<br>1. Open the Login page (/login).<br>2. Enter registered Email 'locktest@example.com' and wrong Password 'WrongPass!1'.<br>3. Click 'Sign In' 5 consecutive times.<br>4. Attempt a 6th login with the valid password.
- **Expected Result:** After the 5th failed attempt, the account locks for 15 minutes and displays an account-lockout security alert.
- **Actual Result:** No lockout occurs; unlimited failed attempts are accepted and the 6th attempt logs in immediately.

### `BUG-004`: Top navigation 'Children's Books' category menu link fails to respond due to unescaped apostrophe in JS handler
- **Category:** Functional | **Module:** Navigation
- **Severity:** **Medium** | **Priority:** `P2 - Medium` | **Status:** `Open`
- **Environment:** Windows 11 Pro | Chrome 131.0 (1920x1080) | Build v1.2.0-staging
- **Description:** Clicking 'Children's Books' in the top category dropdown does nothing and throws a JavaScript SyntaxError in the browser console because of an unescaped single quote.
- **Steps to Reproduce:**<br>1. Open the Homepage.<br>2. Hover over or click 'Categories' in the top navigation bar.<br>3. Click 'Children's Books'.
- **Expected Result:** Browser navigates to /catalog?category=childrens-books and displays matching titles.
- **Actual Result:** Page remains unchanged; DevTools Console logs 'Uncaught SyntaxError: Unexpected identifier s'.

### `BUG-005`: 'Apply Coupon' button on Shopping Cart page is completely unresponsive on click
- **Category:** Functional | **Module:** Shopping Cart / Buttons
- **Severity:** **Medium** | **Priority:** `P2 - Medium` | **Status:** `Open`
- **Environment:** Windows 11 | Chrome 131 & Firefox 133 | Build v1.2.0-staging
- **Description:** Entering a promotional discount code in the Shopping Cart coupon input and clicking 'Apply Coupon' triggers no network call, loading indicator, or feedback message.
- **Steps to Reproduce:**<br>1. Add 'Clean Code' ($35.00) to the Shopping Cart and open /cart.<br>2. Enter promo code 'WELCOME10' into the Coupon Code field.<br>3. Click the 'Apply Coupon' button.
- **Expected Result:** System validates the coupon code and either applies a 10% discount or shows an invalid-coupon message.
- **Actual Result:** Clicking 'Apply Coupon' produces zero visual feedback and fires no XHR/fetch request.

### `BUG-006`: Global book search ignores active Category filter and returns unrelated books from all categories
- **Category:** Functional | **Module:** Search Functionality
- **Severity:** **Medium** | **Priority:** `P2 - Medium` | **Status:** `Open`
- **Environment:** Windows 11 Pro | Chrome 131.0 (1920x1080) | Build v1.2.0-staging
- **Description:** When a user selects a specific category (e.g., 'Biography') and searches within that view, the search query resets category scoping and returns unrelated Fiction and Cooking books.
- **Steps to Reproduce:**<br>1. Navigate to Catalog and filter by Category = 'Software Engineering'.<br>2. Type 'Design' in the catalog search box and press Enter.<br>3. Review the category tags on returned results.
- **Expected Result:** Search results should match 'Design' scoped within 'Software Engineering' (or clearly indicate filter reset).
- **Actual Result:** Results include 'Interior Design Basics' and 'Floral Cake Design' while the 'Software Engineering' filter chip still appears active.

### `BUG-007`: Sorting catalog by 'Price: Low to High' sorts prices alphabetically as strings ($105.00 appears before $19.99)
- **Category:** Functional | **Module:** Catalog Sorting
- **Severity:** **Medium** | **Priority:** `P2 - Medium` | **Status:** `Open`
- **Environment:** Windows 11 Pro | Chrome 131.0 (1920x1080) | Build v1.2.0-staging
- **Description:** The catalog sort comparator compares formatted price strings rather than numeric float values, resulting in three-digit book prices appearing ahead of cheaper two-digit prices.
- **Steps to Reproduce:**<br>1. Open the Book Catalog page (/catalog).<br>2. Select 'Price: Low to High' from the 'Sort By' dropdown.<br>3. Inspect the sequence of book prices on Page 1.
- **Expected Result:** Books are ordered numerically from lowest to highest price (e.g., $12.50, $19.99, $35.00, $105.00).
- **Actual Result:** Books priced at '$105.00' and '$120.00' appear before '$19.99' and '$25.00'.

### `BUG-008`: Cart quantity input field accepts negative numbers (e.g., '-2'), resulting in a negative cart subtotal
- **Category:** Validation | **Module:** Shopping Cart / Input Validation
- **Severity:** **Critical** | **Priority:** `P1 - High` | **Status:** `Open`
- **Environment:** Windows 11 Pro | Chrome 131.0 (1920x1080) | Build v1.2.0-staging
- **Description:** Manually typing a negative integer into the Cart quantity box bypasses min='1' validation and multiplies unit price by a negative number, corrupting the order total.
- **Steps to Reproduce:**<br>1. Add 'Refactoring' ($45.00) to the Shopping Cart and navigate to /cart.<br>2. Double-click the Quantity input box, type '-2', and press Tab/Enter.<br>3. Observe the calculated Cart Subtotal.
- **Expected Result:** Quantity field rejects values < 1 (or resets to 1) and displays 'Quantity must be at least 1.'
- **Actual Result:** Quantity updates to '-2' and Cart Subtotal displays '-$90.00'.

### `BUG-009`: Checkout Postal/ZIP Code and Phone fields accept alphabetic characters and special symbols without validation
- **Category:** Validation | **Module:** Checkout Form
- **Severity:** **Medium** | **Priority:** `P2 - Medium` | **Status:** `Open`
- **Environment:** Windows 11 Pro | Chrome 131.0 (1920x1080) | Build v1.2.0-staging
- **Description:** The Shipping Address form lacks numeric/format validation on Postal Code and Contact Phone, allowing meaningless values like 'ABCDEF' to proceed to payment.
- **Steps to Reproduce:**<br>1. Log in, add a book to cart, and navigate to Checkout (/checkout).<br>2. Enter 'ABCDEF' in Postal Code and 'XYZ-PHONE!!' in Phone Number.<br>3. Fill remaining address fields and click 'Continue to Payment'.
- **Expected Result:** Inline validation errors appear for invalid Postal Code and Phone Number formats.
- **Actual Result:** Form accepts alphabetic strings in both fields and advances to the Payment step.

### `BUG-010`: Credit Card Expiry Date input lacks client-side validation for past dates, missing inline error message
- **Category:** Validation | **Module:** Checkout Payment Form
- **Severity:** **Low** | **Priority:** `P3 - Low` | **Status:** `Open`
- **Environment:** Windows 11 Pro | Chrome 131.0 (1920x1080) | Build v1.2.0-staging
- **Description:** Submitting an obviously expired date (e.g., 01/2021) triggers no client-side field validation; instead the form posts to the server and shows a generic banner without highlighting the Expiry field.
- **Steps to Reproduce:**<br>1. Proceed to the Payment section on Checkout.<br>2. Enter Card Number, CVV, and Expiry Date '01/21'.<br>3. Click 'Place Order'.
- **Expected Result:** Client-side validation immediately highlights the Expiry Date input with 'Card expiration date cannot be in the past.'
- **Actual Result:** No inline field message appears; form submits over the network before failing with a generic top banner.

### `BUG-011`: Book Review submission form allows empty/whitespace-only reviews without displaying required-field warning
- **Category:** Validation | **Module:** Contact / Review Form
- **Severity:** **Low** | **Priority:** `P3 - Low` | **Status:** `Open`
- **Environment:** Windows 11 Pro | Chrome 131.0 (1920x1080) | Build v1.2.0-staging
- **Description:** Users can submit a blank review containing only spaces on the Book Details page, publishing empty review cards in the customer reviews feed.
- **Steps to Reproduce:**<br>1. Log in and open the Book Details page for 'Clean Code'.<br>2. Select a 5-star rating, enter four spaces '    ' in the Review Comment box, and click 'Submit Review'.
- **Expected Result:** System trims whitespace and displays 'Review comment cannot be empty.'
- **Actual Result:** Blank review card is published publicly under Customer Reviews.

### `BUG-012`: Rapidly double-clicking 'Place Order' submits two concurrent transactions and creates duplicate orders
- **Category:** Functional | **Module:** Checkout / Payment Button
- **Severity:** **Critical** | **Priority:** `P1 - High` | **Status:** `Open`
- **Environment:** Windows 11 Pro | Chrome 131.0 (1920x1080) | Build v1.2.0-staging
- **Description:** The 'Place Order' button is not disabled upon initial click and lacks idempotency token protection, causing customers who double-click to be billed twice.
- **Steps to Reproduce:**<br>1. Log in, add 'Clean Code' ($35.00) to cart, and complete Shipping & valid Card fields on /checkout.<br>2. Rapidly double-click the 'Place Order' button.<br>3. Check 'My Account -> Order History'.
- **Expected Result:** 'Place Order' button disables immediately on the first click and processes exactly one order.
- **Actual Result:** Two identical orders (#OBS-10090 and #OBS-10091) are created and billed twice.

### `BUG-013`: Long book titles overlap with price badge and 'In Stock' pill on mobile viewport (390x844)
- **Category:** UI / Visual | **Module:** Catalog Page Layout (Mobile)
- **Severity:** **Medium** | **Priority:** `P2 - Medium` | **Status:** `Open`
- **Environment:** iOS 17 / Chrome Mobile Viewport (390x844) | Build v1.2.0-staging
- **Description:** Book cards use fixed height with absolute positioning for the price row, causing 3-line book titles to collide directly over the price text on mobile screens.
- **Steps to Reproduce:**<br>1. Open Chrome DevTools and set responsive viewport to iPhone 14 Pro (390x844).<br>2. Navigate to /catalog.<br>3. Observe book cards with titles longer than 45 characters.
- **Expected Result:** Long book titles wrap cleanly or truncate with ellipsis ('...') while preserving vertical spacing above the price badge.
- **Actual Result:** Title text directly overlaps the '$42.99' price label, making both unreadable.

### `BUG-014`: Order Confirmation email service and 'Download Invoice (PDF)' link fail with HTTP 503 Service Unavailable
- **Category:** Functional | **Module:** Order Confirmation / Email & Links
- **Severity:** **High** | **Priority:** `P1 - High` | **Status:** `Open`
- **Environment:** Windows 11 Pro | Chrome 131.0 (1920x1080) | Build v1.2.0-staging
- **Description:** After completing checkout, no confirmation email arrives and clicking 'Download Invoice (PDF)' opens a raw HTTP 503 error screen due to receipt worker failure.
- **Steps to Reproduce:**<br>1. Complete a valid purchase to reach the Order Confirmation page.<br>2. Click 'Download Invoice (PDF)' and check registered email inbox.
- **Expected Result:** PDF invoice downloads cleanly and confirmation email arrives within 2 minutes.
- **Actual Result:** Invoice link fails with HTTP 503 Service Unavailable and no confirmation email is sent.

### `BUG-015`: 'Add to Cart' buttons are vertically misaligned across book cards in the same grid row
- **Category:** UI / Visual | **Module:** Catalog Cards Alignment
- **Severity:** **Low** | **Priority:** `P3 - Low` | **Status:** `Open`
- **Environment:** Windows 11 Pro | Chrome 131.0 (1920x1080) | Build v1.2.0-staging
- **Description:** In the 4-column desktop catalog grid, cards with 1-line titles place the 'Add to Cart' button 28px higher than neighboring cards with 2-line titles instead of pinning buttons to card footers.
- **Steps to Reproduce:**<br>1. Open /catalog on a 1920x1080 desktop browser.<br>2. Compare horizontal alignment of 'Add to Cart' buttons across any 4-card row.
- **Expected Result:** All 'Add to Cart' buttons in a grid row align along a uniform horizontal baseline at the bottom of each card.
- **Actual Result:** Buttons sit at uneven vertical heights across every row, creating a jagged layout.

### `BUG-016`: Saving international phone prefix '+' in My Account Profile triggers unhandled HTTP 500 error
- **Category:** Functional | **Module:** Account Profile Form
- **Severity:** **High** | **Priority:** `P2 - Medium` | **Status:** `Open`
- **Environment:** Windows 11 Pro | Chrome 131.0 (1920x1080) | Build v1.2.0-staging
- **Description:** Updating a user's phone number with a standard E.164 '+' country code (e.g., '+92-300-1234567') causes an unhandled backend parser exception and leaves the Save button spinning.
- **Steps to Reproduce:**<br>1. Log in and navigate to 'My Account -> Profile Settings'.<br>2. Enter '+92-300-1234567' in the Phone Number field.<br>3. Click 'Save Changes'.
- **Expected Result:** Profile saves the international phone number and displays 'Profile updated successfully.'
- **Actual Result:** API PUT /api/profile returns HTTP 500 Internal Server Error and UI spinner hangs indefinitely.

### `BUG-017`: Inconsistent typography, button styling, and overflowing footer newsletter box on tablet viewport (768px)
- **Category:** UI / Visual | **Module:** Header / Footer Styling
- **Severity:** **Low** | **Priority:** `P3 - Low` | **Status:** `Open`
- **Environment:** Windows 11 | Chrome 131 (768x1024 Tablet Viewport) | Build v1.2.0-staging
- **Description:** Checkout uses Times New Roman serif font with square corners on buttons while the rest of the site uses Inter sans-serif with 8px rounded buttons; additionally the footer Subscribe button overflows horizontally at 768px.
- **Steps to Reproduce:**<br>1. Compare font family and button styles between /cart and /checkout.<br>2. Resize browser viewport to 768px width and scroll to the footer newsletter widget.
- **Expected Result:** Consistent brand font (Inter) and button styling across pages, with responsive footer controls staying inside container bounds.
- **Actual Result:** Checkout reverts to default Times New Roman serif font, and footer 'Subscribe' button overflows 45px outside the right viewport edge causing horizontal scroll.

### `BUG-018`: Clicking browser 'Back' from Book Details loses catalog scroll position, pagination page, and active filters
- **Category:** Usability | **Module:** Catalog Navigation & State
- **Severity:** **Medium** | **Priority:** `P2 - Medium` | **Status:** `Open`
- **Environment:** Windows 11 | Chrome 131 & Firefox 133 | Build v1.2.0-staging
- **Description:** Filter and page parameters are not synced to URL query strings; returning from a Book Details page resets the shopper back to unfiltered Page 1.
- **Steps to Reproduce:**<br>1. On /catalog, filter by 'Science', sort by 'Rating', and navigate to Page 3.<br>2. Click any book to view its Book Details.<br>3. Click the browser 'Back' button (or on-page 'Back to Results' link).
- **Expected Result:** User returns to Page 3 with 'Science' filter, 'Rating' sort, and previous scroll offset intact.
- **Actual Result:** All filters and pagination reset to unfiltered Page 1 at the top of the page.

### `BUG-019`: Submitting Login form when session token expires displays cryptic technical code 'ERR_AUTH_TOKEN_5002' instead of clear message
- **Category:** Usability | **Module:** Error Messages / Login
- **Severity:** **Medium** | **Priority:** `P2 - Medium` | **Status:** `Open`
- **Environment:** Windows 11 Pro | Chrome 131.0 (1920x1080) | Build v1.2.0-staging
- **Description:** When a user leaves the Login tab idle >15 minutes and signs in, the UI surfaces a raw internal exception string rather than guiding the user to refresh or retry.
- **Steps to Reproduce:**<br>1. Open /login and leave the tab idle for 16 minutes until CSRF/session token expires.<br>2. Enter valid credentials and click 'Sign In'.
- **Expected Result:** System silently refreshes token or displays 'Your session expired. Please sign in again.'
- **Actual Result:** Red banner displays raw technical string: 'Exception ERR_AUTH_TOKEN_5002: Nonce mismatch at AuthFilter.java:84'.

### `BUG-020`: 'Clear Entire Cart' button immediately deletes all cart items without confirmation dialog or Undo option
- **Category:** Usability | **Module:** Shopping Cart UX
- **Severity:** **Low** | **Priority:** `P3 - Low` | **Status:** `Open`
- **Environment:** Windows 11 Pro | Chrome 131.0 (1920x1080) | Build v1.2.0-staging
- **Description:** Placed directly adjacent to 'Update Cart' with identical secondary styling, 'Clear Entire Cart' wipes multi-item carts on a single accidental click without confirmation.
- **Steps to Reproduce:**<br>1. Add 4 different books to the Shopping Cart and open /cart.<br>2. Click 'Clear Entire Cart' once.
- **Expected Result:** A confirmation modal ('Remove all 4 items from your cart?') or a 5-second 'Undo' toast is presented.
- **Actual Result:** All 4 books are permanently wiped immediately with no confirmation prompt or Undo recovery.

