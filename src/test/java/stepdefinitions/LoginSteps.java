package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import org.junit.Assert;
import pages.LoginPage;
import managers.DriverManager;

public class LoginSteps {
    
    LoginPage loginPage = new LoginPage();
    
    @Given("I open the browser and navigate to login page")
    public void openBrowserAndNavigate() {
        DriverManager.getDriver().get("https://www.saucedemo.com");
        System.out.println(" Navigated to login page");
    }
    
    @When("I enter username {string} and password {string}")
    public void enterCredentials(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
    }
    
  
    @When("I click on login button")
    public void clickLoginButton() {
        loginPage.clickLogin();
        
        // Slow down - actions dekhne ke liye
        try {
            System.out.println(" Waiting 5 seconds to see the action...");
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    
    @Then("I should be redirected to products page")
    public void verifyLoginSuccess() {
        Assert.assertTrue(" Login should be successful", loginPage.isLoginSuccessful());
        System.out.println(" Login successful - redirected to products page");
    }
    
    @Then("I should see error message")
    public void verifyErrorMessage() {
        Assert.assertTrue(" Error message should be displayed", loginPage.isErrorMessageDisplayed());
        System.out.println(" Error message displayed correctly");
    }
  
    @And("I close the browser")
    public void closeBrowser() {
        // Reduced wait time
        try {
            System.out.println(" Waiting 3 seconds for manual verification...");
            Thread.sleep(3000); // Only 3 seconds
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        DriverManager.quitDriver();
        System.out.println(" Browser closed successfully!");
    }
}