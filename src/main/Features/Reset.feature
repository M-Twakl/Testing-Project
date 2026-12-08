@Regression @Reset
Feature: user should be able to reset password
  Background: user go to login page
    Given user open login page for reset

  # valid reset
  @Smoke
  Scenario: user could reset password successfully
    When user click on forgetPassword
    Then user navigate to forgetPage and enter his email "leqaahani@example.com"
    And user click on Recovery Button
    And password will be reset

  # invalid reset
  Scenario: user couldn't reset password with unregistered email
    When user click on forgetPassword
    Then user navigate to forgetPage and enter his email "user@example.com"
    And user click on Recovery Button
    And password will not be reset