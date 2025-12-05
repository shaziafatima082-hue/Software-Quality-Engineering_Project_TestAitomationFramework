Feature: Excel Data Driven Tests
  Testing with data from Excel file

  @excel
  Scenario: Test with Excel data row 1
    Given I open browser for Excel data test
    When I login with data from Excel row 1
    Then I should see result as per Excel
    And I close browser after Excel test

  @excel  
  Scenario: Test with Excel data row 2
    Given I open browser for Excel data test
    When I login with data from Excel row 2
    Then I should see result as per Excel
    And I close browser after Excel test

  @excel
  Scenario: Test with Excel data row 3
    Given I open browser for Excel data test
    When I login with data from Excel row 3
    Then I should see result as per Excel
    And I close browser after Excel test