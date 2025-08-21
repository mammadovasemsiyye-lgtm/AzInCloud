@Slider
Feature: Slider navigation

  Scenario:  Move slider forward twice and back once

    Given User is in the Home Page
    When  User scrolls "News slide"section
    When  User clicks the next button
    And   User clicks the previous button
    Then  User clicks "See More" button on this page


