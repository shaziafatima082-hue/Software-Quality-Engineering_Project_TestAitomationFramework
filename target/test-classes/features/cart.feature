Feature: Shopping Cart
  As a user I want to manage my shopping cart

  @cart
  Scenario: View cart with items
    Given I am logged in as "standard_user"
    When I add first product to cart
    And I go to cart page
    Then I should be on cart page
    And cart should have 1 items
    And I close the browser

  @cart
  Scenario: Remove item from cart page
    Given I am logged in as "standard_user"
    When I add first product to cart
    And I go to cart page
    And I remove product from cart
    Then cart should be empty
    And I close the browser