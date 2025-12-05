package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import org.junit.Assert;
import pages.LoginPage;
import managers.DriverManager;
import utilities.ExcelReader;

public class ExcelLoginSteps {
    
    LoginPage loginPage = new LoginPage();
    Object[][] testData = ExcelReader.getLoginTestData();
    int currentRow = 0;
    
    @Given("I open browser for Excel data test")
    public void openBrowserForExcelTest() {
        DriverManager.getDriver().get("https://www.saucedemo.com");
        System.out.println(" Excel Data Test - Browser opened");
    }
    
    @When("I login with data from Excel row {int}")
    public void loginWithExcelData(int rowNumber) {
        this.currentRow = rowNumber - 1; // Excel row 1 = array index 0
        
        if (currentRow < testData.length) {
            String username = (String) testData[currentRow][0];
            String password = (String) testData[currentRow][1];
            
            loginPage.enterUsername(username);
            loginPage.enterPassword(password);
            loginPage.clickLogin();
            
            System.out.println(" Testing with Excel data - Row " + rowNumber + ": " + username);
        }
    }
    
    @Then("I should see result as per Excel")
    public void verifyResultAsPerExcel() {
        if (currentRow < testData.length) {
            String expectedResult = (String) testData[currentRow][2];
            boolean actualResult = loginPage.isLoginSuccessful();
            
            if (expectedResult.equals("success")) {
                Assert.assertTrue("Login should be successful for Excel data", actualResult);
                System.out.println(" Excel Test PASSED - Expected: success, Got: success");
            } else {
                Assert.assertFalse("Login should fail for Excel data", actualResult);
                System.out.println(" Excel Test PASSED - Expected: error, Got: error");
            }
        }
    }
    
    @And("I close browser after Excel test")
    public void closeBrowserAfterExcelTest() {
        DriverManager.quitDriver();
        System.out.println("🔚 Excel Data Test completed");
    }
}