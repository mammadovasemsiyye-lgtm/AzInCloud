@Blog
Feature: Blog page Functionality

  Scenario:   Blog  Cards  Navigate

    When  User scrolls  section
    And   User clicks selector
    Then  User clicks and chooses Blog option
    When  User clicks a random blog card
    And   Scrolls Blog card Detail
    Then   User goes HomePage


