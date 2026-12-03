Feature: User Registration and Authentication
  As a bookstore visitor or returning customer
  I want to create an account and authenticate securely
  So that I can manage my profile and complete book purchases

  Scenario: Successful registration with valid user details
    Given the guest user is on the "Sign Up" page
    When the user enters Full Name "Saleh Khattak", unregistered Email "saleh@example.com", and Password "ReadBooks@2026"
    And the user clicks the "Create Account" button
    Then the system should create the new user account
    And redirect the user to the bookstore homepage with a welcome message "Welcome, Saleh Khattak!"

  Scenario: Registration fails when using an already registered email
    Given an account already exists with the email "saleh@example.com"
    And the guest user is on the "Sign Up" page
    When the user attempts to register with the email "saleh@example.com" and valid password "ReadBooks@2026"
    Then the system should prevent account creation
    And display the validation error "An account with this email address already exists."

  Scenario: Successful user login with valid credentials
    Given a registered customer exists with email "saleh@example.com" and password "ReadBooks@2026"
    And the user is on the "Login" page
    When the user enters email "saleh@example.com" and password "ReadBooks@2026"
    And clicks the "Sign In" button
    Then the system should authenticate the user session
    And display the user's account menu in the navigation header
