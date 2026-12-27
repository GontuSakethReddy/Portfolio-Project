Feature: User Authentication

  Background:
    Given the user is on the homepage
    When the user navigates to the Signup/Login page

  @Smoke
  Scenario Outline: TC_AUTH_02 Login with valid credentials

    And enters email "<email>" and password "<password>"
    And clicks the Login button
    Then the navbar should show "<message>"
    Examples:
      | email | password | message |
      |s@email.com | 123 | Logged in as s |
    
  @Negative
  Scenario Outline: TC_AUTH_03 Login with invalid credentials

    And enters invalid email "<email>" and invalid password "<password>"
    And clicks the Login button
    Then an error "<message>" should appear
    Examples:
      | email | password | message |
      | wrong@email.com | wrongpass | Your email or password is incorrect! |
      | random@email.com| random    | Your email or password is incorrect! |

  @Smoke
  Scenario: TC_AUTH_04 Logout from account

    And enters email "s@email.com" and password "123"
    And clicks the Login button
    And the navbar should show "Logged in as s"
    And clicks Logout button
    Then user is navigated to login page











