@scenario1

Feature: Login in Sample App

  Scenario: Login with random username and password
    Given the main page is open
    When the use clicks on "Sample App" link
    Then the Sample App page is shown
    When the user login with random username and a password
    Then The Welcome message is displayed with the information