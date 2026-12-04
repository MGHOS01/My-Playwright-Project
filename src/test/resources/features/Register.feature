Feature: To Test Registration  Functionality

  @RegisterTest
  Scenario: Testing the Registration Functionality
    When user clicks on Login Button
    Then the user should land on login Page
    Given the user clicks on "register-link"
    Then the user clicks on "full-name"
    Then the user clicks on "email"
    Then the user clicks on "phone"
    Then the user clicks on "reg-username"
    Then the user clicks on "reg-password"
    Then the user clicks on "confirm-password"
#    Then the user selects the radio-button "Female"
#    Then the user selects the radio-button " Other / Prefer not to say"
#    Then the user selects the radio-button "Female"
    Then the user selects the radio-button " Male"
    Then the user selects the Country
    Then the user check the checkbox "terms"
    Then the user check the checkbox "gdpr-consent"
    Then the user check the checkbox "newsletter"
    Then the user clicks on "register-submit"






