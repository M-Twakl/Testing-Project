@Regression @AddToCart
Feature: user could add different products to Shopping cart
  Background:
    Given user open the home page

  @Smoke
  Scenario: user add product to shopping cart
    When user click on the add to cart button
    And choose the specified features of the product
    And confirm adding to shopping cart
    Then The product added successfully to shopping cart

  Scenario: user couldn't add product without choosing required features
    When user click on the add to cart button
    And confirm adding to shopping cart
    Then error message is displayed for missing product features
