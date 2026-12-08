@Regression @Register
Feature: Users could register with new accounts
  Background: User goes to register page
    Given User go to register page

  @Smoke
  Scenario: user could register with valid data successfully
    When User select the type of gender
    And User enter the first and last name
    And User enter the email
    And User enter and confirm the password
    And User click on register button
    Then success message is displayed

  Scenario: user couldn't register with mismatched password
    When User select the type of gender
    And User enter the first and last name
    And User enter the email
    And User enter mismatched password and confirm password
    And User click on register button
    Then registration error message is displayed