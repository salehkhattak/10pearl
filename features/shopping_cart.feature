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
