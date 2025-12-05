Feature: Database and Redis Integration Tests
  Testing data integration with database and Redis

  @database
  Scenario: Get product name from database
    Given I open the browser and navigate to login page
    When I enter username "standard_user" and password "secret_sauce"
    And I click on login button
    And I get product name from database
    Then I should see product name from DB
    And I close the browser

  @redis
  Scenario: Save session token to Redis
    Given I open the browser and navigate to login page
    When I enter username "standard_user" and password "secret_sauce"
    And I click on login button
    And I save session token to Redis for "standard_user"
    Then I should be able to retrieve session token
    And I close the browser