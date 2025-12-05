Feature: Login to SauceDemo Website
  As a user I want to login to SauceDemo website

  Scenario: Successful login with valid credentials
    Given I open the browser and navigate to login page
    When I enter username "standard_user" and password "secret_sauce"
    And I click on login button
    Then I should be redirected to products page
    And I close the browser

  Scenario: Failed login with invalid password
    Given I open the browser and navigate to login page
    When I enter username "standard_user" and password "wrong_password"
    And I click on login button
    Then I should see error message
    And I close the browser