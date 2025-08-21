@Login
Feature: Login Function

  Scenario Outline: Successful login with valid credentials
    Given User navigate to  the homepage
    And   User clicks on the login button
    When  User enters "<email>" and "<password>"
    Then  Clicks on the Daxil ol  button and proceeds to the homepage
    And   User clicks Məlumatlar button
    Then  User clicks Bulud konsolu button
    Then  User goes home page

    Examples:
      | email                           | password   |
      | mammadovasemsiyye@gmail.com     | Semsiyye1212@m |

