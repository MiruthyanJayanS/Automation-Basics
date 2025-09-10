Feature: Automation Testing Modules

  Scenario: User login with valid credentials
    Given I am on the login page
    When I enter valid username and password
    And I submit the login form
    Then I should be logged in successfully

  Scenario: Select radio buttons and checkboxes
    Given I am on the radio and checkbox form
    When I select a radio button and checkboxes
    Then my selections should be recorded

  Scenario: Select an option from drop-down menu
    Given I am on the drop-down menu page
    When I select an option from the menu
    Then the option should be selected

  Scenario: File upload and download
    Given I am on the file handling page
    When I upload a valid file
    Then the upload should be successful
    When I download a file
    Then the download should complete

  Scenario: Select dates with date pickers
    Given I am on the date picker page
    When I select dates using all pickers
    Then the selected dates should be shown
