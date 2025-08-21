@Language
Feature: Language Switching on Homepage

  As a website user
  I want to change the website language
  So that I can view the content in my preferred language

  Background:
    Given   The user is on the homepage

  Scenario: Switching from Azerbaijani to English via Russian

    When   The user clicks the language selection button
    And    The user selects Russian from the language options
    Then   The user selects English from the language options
    Then   The User clicks Contact page





