@Contact
Feature: Social media link click and subscription process

  Scenario Outline: User subscribes by entering their email
    Given  The user is on the Contact page
    When   User enters "<email>"
    And    The user clicks the Subscribe button
    Then   The User close modal
    Then   The User goes to the HomePage
    When   The user clicks the Person button
    When  The user clicks Logout


    Examples:
      | email                            |
      | mammadovasemsiyye@gmail.com      |
