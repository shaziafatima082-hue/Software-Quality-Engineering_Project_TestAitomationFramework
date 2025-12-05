package stepdefinitions;

import io.cucumber.java.en.Then;
import org.junit.Assert;
import managers.DriverManager;

public class CommonSteps {
    
    @Then("I should see page title containing {string}")
    public void verifyPageTitle(String expectedTitle) {
        String actualTitle = DriverManager.getDriver().getTitle();
        Assert.assertTrue(" Page title should contain: " + expectedTitle, 
                         actualTitle.contains(expectedTitle));
        System.out.println(" Page title verified: " + actualTitle);
    }
    
    @Then("I should see URL containing {string}")
    public void verifyPageURL(String expectedURL) {
        String actualURL = DriverManager.getDriver().getCurrentUrl();
        Assert.assertTrue(" URL should contain: " + expectedURL, 
                         actualURL.contains(expectedURL));
        System.out.println(" URL verified: " + actualURL);
    }
}