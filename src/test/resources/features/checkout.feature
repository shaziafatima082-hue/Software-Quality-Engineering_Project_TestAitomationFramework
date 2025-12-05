Feature: Checkout Process
  As a user I want to complete the checkout process

  @checkout
  Scenario: Complete checkout successfully
    Given I am logged in as "standard_user"
    When I add first product to cart
    And I go to cart page
    And I proceed to checkout
    And I fill checkout information with "John", "Doe", "12345"
    And I complete the purchase
    Then I should see order confirmation
    And I close the browser

  @checkout
  Scenario: Checkout with missing information
    Given I am logged in as "standard_user"
    When I add first product to cart
    And I go to cart page
    And I proceed to checkout
    And I fill checkout information with "", "", ""
    Then I should see checkout error message
    And I close the browser