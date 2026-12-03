Feature: User Account and Order History Management
  As a registered customer
  I want to manage my profile details and view past orders
  So that I can keep my delivery info accurate and track my book purchases

  Scenario: View past order history and status tracking
    Given a logged-in customer has previously placed order "#OBS-10042"
    When the customer navigates to "My Account" and selects "Order History"
    Then the system should display order "#OBS-10042" along with its order date, total amount, and current status "Shipped"
