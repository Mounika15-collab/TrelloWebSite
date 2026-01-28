Feature: Login functionality
  @login
  Scenario: Successful login with valid credentials
    Given user is on home page
    When user enters valid username
    And click on continue button and enter password
    And click on login button
    Then the user should redirected to the homepage


