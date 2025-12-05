
package stepdefinitions;

import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import pages.CheckoutPage;

public class CheckoutSteps {
    
    CheckoutPage checkoutPage = new CheckoutPage();
    
    @When("I fill checkout information with {string}, {string}, {string}")
    public void fillCheckoutInfo(String firstName, String lastName, String zipCode) {
        checkoutPage.fillCheckoutInfo(firstName, lastName, zipCode);
        checkoutPage.clickContinue();
    }
    
    @When("I complete the purchase")
    public void completePurchase() {
        checkoutPage.clickFinish();
    }
    
    @Then("I should see order confirmation")
    public void verifyOrderConfirmation() {
        Assert.assertTrue("Order should be confirmed", checkoutPage.isOrderConfirmed());
        System.out.println(" Order completed successfully");
    }
    
    @Then("I should see checkout error message")
    public void verifyCheckoutErrorMessage() {
        Assert.assertTrue("Checkout error should be displayed", checkoutPage.isErrorMessageDisplayed());
        System.out.println(" Checkout error displayed");
    }
    
    @Then("I should be on checkout page")
    public void verifyCheckoutPage() {
        Assert.assertTrue("Should be on checkout page", checkoutPage.isOnCheckoutPage());
        System.out.println(" On checkout page");
    }
}