Feature: User Login

  Scenario: Submitting the user login form
    Given I am on the user login page
    When I enter the name
    And I enter the email
    And I enter the address
    And I enter the phone
    Then the user form submission should succeed