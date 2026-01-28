Feature: Trello Board Management
  Background:
    Given user is on home page
    When user enters valid username
    And click on continue button and enter password
    And click on login button
    Then the user should redirected to the homepage

  @createBoard
  Scenario: user can able to create new board
    When user clicks on Create board button
    And user enters board title
      |BoardName|Random|
    And user clicks on create button
    Then new board should be created successfully



