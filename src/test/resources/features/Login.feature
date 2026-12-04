Feature: To Test Login Test Functionality

  @LoginTest
  Scenario: Testing the login Functionality
    When user clicks on Login Button
    Then the user should land on login Page
    Given user enters data "username"
    When user enters data "password"
    Then the user click on "Remember me"
    Then the user click on "Sign in"
    Then user validates the status message "expectedMessage" successfully

  @LoginTest
  Scenario: Testing the login Functionality
    When user clicks on Login Button
    Then the user should land on login Page
    Given user enters data "username1"
    When user enters data "password"
    Then the user click on "Remember me"
    Then the user click on "Sign in"
    Then user validates the status message "expectedMessage" successfully




