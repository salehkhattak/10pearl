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
