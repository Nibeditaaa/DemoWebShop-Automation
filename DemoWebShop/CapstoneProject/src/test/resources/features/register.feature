Feature: Registration

  Scenario: Create a new user account and login with the same credentials
    Given the user is on the registration page
    When the user registers with valid details
    Then the user account should be created successfully
    And the user logs in using the registered email and password
    Then user should validate logout button

    
    Scenario: Create a new user account and login with the wrong credentials
    Given the user is not on the registration page
    When the user registers with invalid details
    Then the user account should not be created successfully
    And the user could not log in using the registered email and password
    Then user should try again