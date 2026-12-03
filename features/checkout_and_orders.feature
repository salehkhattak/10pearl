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
