# Complete Test Cases Catalog — Online Book Store (`Testworthy`)

**Total Test Cases:** 30  
**CSV Export File:** [`Testworthy_Test_Cases_Export.csv`](Testworthy_Test_Cases_Export.csv)  

---

### `TC-OBS-001` — Verify successful user registration with valid mandatory inputs
- **Testworthy Suite:** TS-01: User Registration & Authentication | **Req ID:** `FR-01`
- **Priority:** `High` | **Type:** `Smoke` | **Automation Candidate:** `Yes (Automation Candidate)` | **Status:** **Pass**
- **Preconditions:** User is not logged in and navigates to the Sign Up page.
- **Test Steps:**<br>1. Open the Online Book Store Sign Up page.<br>2. Enter Full Name 'Saleh Khattak'.<br>3. Enter unregistered Email 'saleh.qa@example.com'.<br>4. Enter Password 'ReadBooks@2026' and Confirm Password 'ReadBooks@2026'.<br>5. Click 'Create Account'.
- **Expected Result:** Account is created successfully, user session starts, and user is redirected to Homepage with 'Welcome, Saleh Khattak!' banner.
- **Actual Result:** Account created and redirected to Homepage with welcome message.

---

### `TC-OBS-002` — Verify registration fails when using an already registered email address
- **Testworthy Suite:** TS-01: User Registration & Authentication | **Req ID:** `FR-01`
- **Priority:** `High` | **Type:** `Negative` | **Automation Candidate:** `Yes (Automation Candidate)` | **Status:** **Pass**
- **Preconditions:** An account with 'saleh.qa@example.com' already exists.
- **Test Steps:**<br>1. Navigate to the Sign Up page.<br>2. Enter Full Name 'Test User'.<br>3. Enter existing Email 'saleh.qa@example.com'.<br>4. Enter valid Password 'ReadBooks@2026'.<br>5. Click 'Create Account'.
- **Expected Result:** System blocks registration and displays inline error: 'An account with this email address already exists.'
- **Actual Result:** System prevented duplicate registration and displayed expected validation error.

---

### `TC-OBS-003` — Verify password complexity validation rejects weak passwords during sign up
- **Testworthy Suite:** TS-01: User Registration & Authentication | **Req ID:** `FR-01, NFR-02`
- **Priority:** `Medium` | **Type:** `Negative` | **Automation Candidate:** `Yes (Automation Candidate)` | **Status:** **Pass**
- **Preconditions:** User is on the Sign Up page.
- **Test Steps:**<br>1. Enter Full Name 'Ali Khan' and Email 'ali.khan@example.com'.<br>2. Enter weak Password '12345' (fewer than 8 chars, no uppercase/special char).<br>3. Click 'Create Account'.
- **Expected Result:** Form submission is blocked and password policy message is shown requiring >=8 characters, 1 uppercase, 1 number, and 1 special character.
- **Actual Result:** Weak password rejected with clear password policy validation message.

---

### `TC-OBS-004` — Verify registered user can log in with valid email and password
- **Testworthy Suite:** TS-01: User Registration & Authentication | **Req ID:** `FR-02`
- **Priority:** `High` | **Type:** `Smoke` | **Automation Candidate:** `Yes (Automation Candidate)` | **Status:** **Pass**
- **Preconditions:** Registered user 'saleh.qa@example.com' exists and is logged out.
- **Test Steps:**<br>1. Navigate to the Login page.<br>2. Enter Email 'saleh.qa@example.com'.<br>3. Enter Password 'ReadBooks@2026'.<br>4. Click 'Sign In'.
- **Expected Result:** User is authenticated and redirected to Homepage with My Account menu visible in header.
- **Actual Result:** User logged in successfully and My Account header menu displayed.

---

### `TC-OBS-005` — Verify login rejection with invalid password and generic security error message
- **Testworthy Suite:** TS-01: User Registration & Authentication | **Req ID:** `FR-02, NFR-02`
- **Priority:** `High` | **Type:** `Negative` | **Automation Candidate:** `Yes (Automation Candidate)` | **Status:** **Pass**
- **Preconditions:** Registered account 'saleh.qa@example.com' exists.
- **Test Steps:**<br>1. Open Login page.<br>2. Enter Email 'saleh.qa@example.com'.<br>3. Enter incorrect Password 'WrongPass@11'.<br>4. Click 'Sign In'.
- **Expected Result:** Authentication fails and displays 'Invalid email or password.' without revealing which field was wrong.
- **Actual Result:** Authentication rejected with 'Invalid email or password.' message.

---

### `TC-OBS-006` — Verify temporary account lockout after 5 consecutive failed login attempts
- **Testworthy Suite:** TS-01: User Registration & Authentication | **Req ID:** `FR-02, NFR-02`
- **Priority:** `High` | **Type:** `Negative` | **Automation Candidate:** `No` | **Status:** **Fail**
- **Preconditions:** Registered user 'locktest@example.com' exists with 0 prior failed attempts.
- **Test Steps:**<br>1. Navigate to Login page.<br>2. Enter Email 'locktest@example.com' and incorrect Password 'BadPass!1'.<br>3. Click 'Sign In' 5 consecutive times.<br>4. Attempt a 6th login using the valid password.
- **Expected Result:** Account locks for 15 minutes after the 5th failed attempt and displays lockout warning even on the 6th attempt.
- **Actual Result:** System allowed 6th login attempt without locking the account after 5 consecutive failures.
- **Linked Defect:** `BUG-003`

---

### `TC-OBS-007` — Verify paginated book catalog loads default books on homepage/catalog page
- **Testworthy Suite:** TS-02: Book Catalog & Search | **Req ID:** `FR-03`
- **Priority:** `High` | **Type:** `Smoke` | **Automation Candidate:** `Yes (Automation Candidate)` | **Status:** **Pass**
- **Preconditions:** Book database contains at least 30 active book listings.
- **Test Steps:**<br>1. Navigate to the Book Store Catalog page.<br>2. Inspect displayed book cards and pagination controls at the bottom.<br>3. Click 'Page 2'.
- **Expected Result:** Page 1 displays 12 book cards with cover, title, author, and price; clicking Page 2 loads the next set of books smoothly.
- **Actual Result:** 12 books rendered per page and Page 2 loaded distinct catalog items.

---

### `TC-OBS-008` — Verify filtering book catalog by category returns only matching category books
- **Testworthy Suite:** TS-02: Book Catalog & Search | **Req ID:** `FR-03`
- **Priority:** `Medium` | **Type:** `Regression` | **Automation Candidate:** `Yes (Automation Candidate)` | **Status:** **Pass**
- **Preconditions:** User is on the Catalog page.
- **Test Steps:**<br>1. Select 'Software Engineering' from the Category sidebar filter.<br>2. Inspect all returned book cards.
- **Expected Result:** Only books categorized under 'Software Engineering' are displayed and active filter chip is visible.
- **Actual Result:** Catalog filtered accurately to Software Engineering titles.

---

### `TC-OBS-009` — Verify sorting book catalog by 'Price: Low to High' orders items accurately
- **Testworthy Suite:** TS-02: Book Catalog & Search | **Req ID:** `FR-03`
- **Priority:** `Medium` | **Type:** `Regression` | **Automation Candidate:** `Yes (Automation Candidate)` | **Status:** **Fail**
- **Preconditions:** User is viewing 'Software Engineering' category with multiple books.
- **Test Steps:**<br>1. Open the 'Sort By' dropdown.<br>2. Select 'Price: Low to High'.<br>3. Compare prices of displayed books from first to last.
- **Expected Result:** Books are sorted in strictly non-decreasing numerical price order (e.g., $19.99, $29.99, $35.00, $45.00).
- **Actual Result:** Books sorted lexicographically as strings ($105.00 appeared before $19.99).
- **Linked Defect:** `BUG-007`

---

### `TC-OBS-010` — Verify keyword search by exact book title returns matching book
- **Testworthy Suite:** TS-02: Book Catalog & Search | **Req ID:** `FR-04`
- **Priority:** `High` | **Type:** `Smoke` | **Automation Candidate:** `Yes (Automation Candidate)` | **Status:** **Pass**
- **Preconditions:** Book 'Clean Code' by Robert C. Martin exists in catalog.
- **Test Steps:**<br>1. Click the global search input on the Homepage.<br>2. Type 'Clean Code' and press Enter.
- **Expected Result:** Search results display 'Clean Code' with cover image, author 'Robert C. Martin', price '$35.00', and stock badge.
- **Actual Result:** Matching book 'Clean Code' returned within 0.6 seconds with complete details.

---

### `TC-OBS-011` — Verify case-insensitive partial search by author name returns all books by author
- **Testworthy Suite:** TS-02: Book Catalog & Search | **Req ID:** `FR-04`
- **Priority:** `Medium` | **Type:** `Regression` | **Automation Candidate:** `Yes (Automation Candidate)` | **Status:** **Pass**
- **Preconditions:** Books by 'Martin Fowler' exist in catalog.
- **Test Steps:**<br>1. Enter 'martin fow' in lowercase in the search bar.<br>2. Click the Search icon.
- **Expected Result:** All books authored by 'Martin Fowler' (e.g., 'Refactoring') are displayed.
- **Actual Result:** Case-insensitive partial author search returned all Martin Fowler books.

---

### `TC-OBS-012` — Verify searching for a non-existent book displays user-friendly empty state
- **Testworthy Suite:** TS-02: Book Catalog & Search | **Req ID:** `FR-04`
- **Priority:** `Medium` | **Type:** `Negative` | **Automation Candidate:** `Yes (Automation Candidate)` | **Status:** **Pass**
- **Preconditions:** User is on the Homepage.
- **Test Steps:**<br>1. Enter 'NonExistentBookXYZ999' into the search bar.<br>2. Submit the search.
- **Expected Result:** System displays 'No books found matching NonExistentBookXYZ999' along with suggested categories.
- **Actual Result:** Empty-state message and category suggestions displayed properly.

---

### `TC-OBS-013` — Verify Book Details page displays complete metadata for selected book
- **Testworthy Suite:** TS-03: Book Details & Inventory | **Req ID:** `FR-05`
- **Priority:** `High` | **Type:** `Smoke` | **Automation Candidate:** `Yes (Automation Candidate)` | **Status:** **Pass**
- **Preconditions:** User searched or browsed to 'The Pragmatic Programmer'.
- **Test Steps:**<br>1. Click on 'The Pragmatic Programmer' card.<br>2. Inspect all elements on the Book Details page.
- **Expected Result:** Page displays Title, Author, Cover Image, ISBN, Publisher, Synopsis, Price ($42.99), Average Rating, 'In Stock' badge, and enabled 'Add to Cart' button.
- **Actual Result:** All metadata fields, cover image, stock indicator, and CTA button rendered accurately.

---

### `TC-OBS-014` — Verify 'Add to Cart' button is disabled for Out-of-Stock books
- **Testworthy Suite:** TS-03: Book Details & Inventory | **Req ID:** `FR-05, FR-06`
- **Priority:** `High` | **Type:** `Negative` | **Automation Candidate:** `Yes (Automation Candidate)` | **Status:** **Pass**
- **Preconditions:** Book 'Design Patterns (Hardcover)' has inventory count = 0.
- **Test Steps:**<br>1. Navigate to Book Details page for 'Design Patterns (Hardcover)'.<br>2. Inspect stock status label and 'Add to Cart' CTA.
- **Expected Result:** Stock status shows 'Out of Stock' and 'Add to Cart' button is disabled/unclickable.
- **Actual Result:** Out of Stock badge displayed and Add to Cart button properly disabled.

---

### `TC-OBS-015` — Verify adding an in-stock book updates cart badge and cart subtotal
- **Testworthy Suite:** TS-04: Shopping Cart Management | **Req ID:** `FR-06`
- **Priority:** `High` | **Type:** `Smoke` | **Automation Candidate:** `Yes (Automation Candidate)` | **Status:** **Pass**
- **Preconditions:** Cart is empty; 'Clean Code' ($35.00) is In Stock.
- **Test Steps:**<br>1. Open Book Details page for 'Clean Code'.<br>2. Select Quantity '2'.<br>3. Click 'Add to Cart'.<br>4. Open the Shopping Cart page.
- **Expected Result:** Header cart badge updates to '2' and Shopping Cart shows 'Clean Code' x 2 with line total and subtotal of '$70.00'.
- **Actual Result:** Header badge updated to 2 and subtotal calculated as $70.00.

---

### `TC-OBS-016` — Verify adding same book again increments existing line-item quantity instead of duplicating row
- **Testworthy Suite:** TS-04: Shopping Cart Management | **Req ID:** `FR-06`
- **Priority:** `Medium` | **Type:** `Regression` | **Automation Candidate:** `Yes (Automation Candidate)` | **Status:** **Pass**
- **Preconditions:** 'Clean Code' (Qty: 1) is already in the cart.
- **Test Steps:**<br>1. Return to 'Clean Code' Book Details page.<br>2. Leave Quantity as '1' and click 'Add to Cart'.<br>3. Open Shopping Cart.
- **Expected Result:** Shopping cart displays a single row for 'Clean Code' with Quantity '2' and total '$70.00'.
- **Actual Result:** Single cart row maintained and quantity incremented to 2.

---

### `TC-OBS-017` — Verify system prevents increasing item quantity beyond available inventory
- **Testworthy Suite:** TS-04: Shopping Cart Management | **Req ID:** `FR-06`
- **Priority:** `Medium` | **Type:** `Negative` | **Automation Candidate:** `Yes (Automation Candidate)` | **Status:** **Pass**
- **Preconditions:** Book 'Domain-Driven Design' has only 3 copies left in stock.
- **Test Steps:**<br>1. Add 3 copies of 'Domain-Driven Design' to cart.<br>2. On the Shopping Cart page, click '+' to increase quantity to 4.
- **Expected Result:** System restricts quantity at 3 and displays warning 'Maximum available stock (3) reached.'
- **Actual Result:** Quantity stayed at 3 and stock limit notification appeared.

---

### `TC-OBS-018` — Verify removing an item from multi-item shopping cart recalculates subtotal immediately
- **Testworthy Suite:** TS-04: Shopping Cart Management | **Req ID:** `FR-07`
- **Priority:** `High` | **Type:** `Regression` | **Automation Candidate:** `Yes (Automation Candidate)` | **Status:** **Pass**
- **Preconditions:** Cart has 'Clean Code' ($35.00) and 'Refactoring' ($45.00); subtotal = $80.00.
- **Test Steps:**<br>1. Open the Shopping Cart page.<br>2. Click 'Remove' icon next to 'Clean Code'.
- **Expected Result:** 'Clean Code' disappears from cart, badge updates to '1', and subtotal recalculates to '$45.00'.
- **Actual Result:** 'Clean Code' removed and subtotal updated immediately to $45.00.

---

### `TC-OBS-019` — Verify guest cart items persist and merge after user logs in at checkout
- **Testworthy Suite:** TS-04: Shopping Cart Management | **Req ID:** `FR-07`
- **Priority:** `Medium` | **Type:** `Regression` | **Automation Candidate:** `No` | **Status:** **Pass**
- **Preconditions:** Guest user has 1 book ('Clean Code') in session cart.
- **Test Steps:**<br>1. Click 'Proceed to Checkout' as a guest.<br>2. Log in with registered account 'saleh.qa@example.com' (which had 0 items).<br>3. View Checkout Order Summary.
- **Expected Result:** Guest cart item 'Clean Code' is preserved in the authenticated user's cart on Checkout.
- **Actual Result:** Guest cart item persisted seamlessly after login.

---

### `TC-OBS-020` — Verify unauthenticated user attempting checkout is redirected to Login page
- **Testworthy Suite:** TS-05: Checkout, Payment & Order Confirmation | **Req ID:** `FR-08`
- **Priority:** `High` | **Type:** `Regression` | **Automation Candidate:** `Yes (Automation Candidate)` | **Status:** **Pass**
- **Preconditions:** Guest user has items in cart and is not logged in.
- **Test Steps:**<br>1. Navigate to Shopping Cart.<br>2. Click 'Proceed to Checkout'.
- **Expected Result:** System redirects user to Login page with returnUrl=/checkout prompt.
- **Actual Result:** Redirected to Login page with prompt to sign in to continue checkout.

---

### `TC-OBS-021` — Verify checkout validation blocks submission when required shipping address fields are empty
- **Testworthy Suite:** TS-05: Checkout, Payment & Order Confirmation | **Req ID:** `FR-08`
- **Priority:** `Medium` | **Type:** `Negative` | **Automation Candidate:** `Yes (Automation Candidate)` | **Status:** **Pass**
- **Preconditions:** Logged-in user is on Checkout page with items in cart.
- **Test Steps:**<br>1. Leave Street Address, City, and Postal Code blank.<br>2. Click 'Continue to Payment'.
- **Expected Result:** Checkout does not advance and highlights mandatory shipping fields with inline error messages.
- **Actual Result:** Inline required-field errors displayed for Street Address, City, and Postal Code.

---

### `TC-OBS-022` — Verify successful checkout and Order ID generation with valid credit card payment
- **Testworthy Suite:** TS-05: Checkout, Payment & Order Confirmation | **Req ID:** `FR-08, FR-09`
- **Priority:** `High` | **Type:** `Smoke` | **Automation Candidate:** `Yes (Automation Candidate)` | **Status:** **Pass**
- **Preconditions:** Logged-in customer is on Checkout with 'Clean Code' ($35.00) in cart.
- **Test Steps:**<br>1. Enter valid Shipping Address 'House 12, Sector F-10, Islamabad, 44000'.<br>2. Select Standard Shipping ($5.00).<br>3. Enter valid Visa test card details and click 'Place Order'.
- **Expected Result:** Payment authorizes ($40.00), stock decrements by 1, cart empties, and Order Confirmation screen displays unique Order ID.
- **Actual Result:** Payment authorized and Order Confirmation displayed Order ID #OBS-10089.

---

### `TC-OBS-023` — Verify checkout handles declined/expired credit card without deducting inventory
- **Testworthy Suite:** TS-05: Checkout, Payment & Order Confirmation | **Req ID:** `FR-08`
- **Priority:** `High` | **Type:** `Negative` | **Automation Candidate:** `Yes (Automation Candidate)` | **Status:** **Pass**
- **Preconditions:** Logged-in customer is on Checkout Payment step.
- **Test Steps:**<br>1. Enter valid shipping details.<br>2. Enter expired/declined test card (Exp: 01/23) and click 'Place Order'.
- **Expected Result:** Order is not created, inventory remains unchanged, cart items are retained, and payment failure alert is displayed.
- **Actual Result:** Declined card rejected gracefully; cart items and inventory preserved.

---

### `TC-OBS-024` — Verify preventing duplicate order charge on rapid double-click of 'Place Order' button
- **Testworthy Suite:** TS-05: Checkout, Payment & Order Confirmation | **Req ID:** `FR-08`
- **Priority:** `High` | **Type:** `Negative` | **Automation Candidate:** `No` | **Status:** **Fail**
- **Preconditions:** Logged-in customer entered valid shipping and card details on Checkout.
- **Test Steps:**<br>1. Rapidly double-click the 'Place Order' submit button before page redirect completes.<br>2. Check Order History and payment transaction logs.
- **Expected Result:** 'Place Order' button disables immediately on first click and only 1 order/transaction is processed.
- **Actual Result:** Button remained active during network request, creating two duplicate orders (#OBS-10090 and #OBS-10091).
- **Linked Defect:** `BUG-012`

---

### `TC-OBS-025` — Verify automated Order Confirmation email receipt is delivered after purchase
- **Testworthy Suite:** TS-05: Checkout, Payment & Order Confirmation | **Req ID:** `FR-09`
- **Priority:** `Medium` | **Type:** `Regression` | **Automation Candidate:** `No` | **Status:** **Blocked**
- **Preconditions:** Order #OBS-10089 was successfully placed by 'saleh.qa@example.com'.
- **Test Steps:**<br>1. Open inbox for 'saleh.qa@example.com' within 2 minutes of checkout.<br>2. Verify email subject, Order ID, itemized breakdown, and total paid.
- **Expected Result:** Confirmation email arrives containing Order #OBS-10089, itemized prices, shipping address, and delivery estimate.
- **Actual Result:** SMTP notification service timed out in staging (HTTP 503); confirmation email could not be verified.
- **Linked Defect:** `BUG-014`

---

### `TC-OBS-026` — Verify downloading PDF invoice from Order Confirmation / Order History
- **Testworthy Suite:** TS-05: Checkout, Payment & Order Confirmation | **Req ID:** `FR-09, FR-10`
- **Priority:** `Low` | **Type:** `Regression` | **Automation Candidate:** `No` | **Status:** **Blocked**
- **Preconditions:** Order confirmation email/receipt service is active for Order #OBS-10089.
- **Test Steps:**<br>1. Open Order #OBS-10089 details page.<br>2. Click 'Download Invoice (PDF)'.
- **Expected Result:** Valid PDF receipt downloads matching order totals and billing info.
- **Actual Result:** Blocked because invoice microservice depends on the down receipt/SMTP worker (BUG-014).
- **Linked Defect:** `BUG-014`

---

### `TC-OBS-027` — Verify logged-in customer can view past orders and fulfillment status in Order History
- **Testworthy Suite:** TS-06: Account Management & NFR Verification | **Req ID:** `FR-10`
- **Priority:** `Medium` | **Type:** `Regression` | **Automation Candidate:** `Yes (Automation Candidate)` | **Status:** **Pass**
- **Preconditions:** Customer has completed at least one order (#OBS-10089).
- **Test Steps:**<br>1. Click 'My Account' -> 'Order History'.<br>2. Locate Order '#OBS-10089'.
- **Expected Result:** Order #OBS-10089 is listed chronologically showing order date, total '$40.00', and status 'Processing'.
- **Actual Result:** Order #OBS-10089 displayed accurately with date, total, and status.

---

### `TC-OBS-028` — Verify updating user profile phone number and default shipping address persists
- **Testworthy Suite:** TS-06: Account Management & NFR Verification | **Req ID:** `FR-10`
- **Priority:** `Medium` | **Type:** `Regression` | **Automation Candidate:** `Yes (Automation Candidate)` | **Status:** **Fail**
- **Preconditions:** Customer is logged into My Account -> Profile Settings.
- **Test Steps:**<br>1. Update Phone Number to '+92-300-1234567' and Address to 'Sector G-11, Islamabad'.<br>2. Click 'Save Changes' and refresh the page.
- **Expected Result:** Success toast appears and updated phone/address values persist after page reload.
- **Actual Result:** Save button showed spinner indefinitely and threw 500 error when '+' character was included in phone field.
- **Linked Defect:** `BUG-016`

---

### `TC-OBS-029` — Verify Homepage load time (<=2.0s) and Search response latency (<=1.0s)
- **Testworthy Suite:** TS-06: Account Management & NFR Verification | **Req ID:** `NFR-01`
- **Priority:** `High` | **Type:** `Smoke` | **Automation Candidate:** `Yes (Automation Candidate)` | **Status:** **Pass**
- **Preconditions:** Staging environment running under baseline traffic.
- **Test Steps:**<br>1. Clear browser cache and open Chrome DevTools Network tab.<br>2. Load Homepage 5 times and record DOMContentLoaded/LCP.<br>3. Execute 5 book title searches and measure API + render time.
- **Expected Result:** Homepage loads in <= 2.0 seconds (P95) and search queries render within <= 1.0 second.
- **Actual Result:** Average Homepage load = 1.42s; Average Search response = 0.58s (within SLA).

---

### `TC-OBS-030` — Verify HTTPS enforcement and XSS input sanitization on search and form inputs
- **Testworthy Suite:** TS-06: Account Management & NFR Verification | **Req ID:** `NFR-02`
- **Priority:** `High` | **Type:** `Negative` | **Automation Candidate:** `Yes (Automation Candidate)` | **Status:** **Pass**
- **Preconditions:** Application accessible over HTTP/HTTPS.
- **Test Steps:**<br>1. Request http://staging-bookstore.example.com and verify redirect.<br>2. Enter '<script>alert(1)</script>' into the Book Search bar and submit.
- **Expected Result:** HTTP redirects to HTTPS (TLS 1.3) with 301/308, and script payload is safely escaped without executing JavaScript.
- **Actual Result:** HTTPS enforced and XSS payload rendered safely as escaped plain text.

---

