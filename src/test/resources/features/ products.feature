Feature: Product Management
  As a user I want to manage products in the store

  @product
  Scenario: Add product to cart
    Given I am logged in as "standard_user"
    When I add first product to cart
    Then cart badge should show "1"
    And I close the browser

  @product  
  Scenario: Remove product from cart
    Given I am logged in as "standard_user"
    When I add first product to cart
    And I remove first product from cart
    Then cart badge should show "0"
    And I close the browser

  @product
  Scenario: Sort products
    Given I am logged in as "standard_user"
    When I sort products by "lohi"
    Then I should be on products page
    And I close the browser