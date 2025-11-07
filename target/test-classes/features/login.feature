

@login
Feature: Login functionality

  Background:
    Given I open the login page

  @smoke @critical
  Scenario: Successful login
    When I login with "user1" and "pass1"
    Then I should see the dashboard

  @regression
  Scenario: Login with invalid credentials
    When I login with "invalidUser" and "wrongPass"
    Then I should see an error message

  @regression @wip
  Scenario: Login with empty fields
    When I login with "" and ""
    Then I should see a validation error

  @data @regression
  Scenario Outline: Login with multiple users
    When I login with "<username>" and "<password>"
    Then I should see the dashboard

    Examples:
      | username | password |
      | user1    | pass1    |
      | user2    | pass2    |
      | admin    | admin123 |

  @smoke @forgot
  Scenario: Forgot password flow
    When I click on the forgot password link
    And I enter my email "user1@example.com"
    And I submit the reset request
    Then I should see a password reset confirmation
