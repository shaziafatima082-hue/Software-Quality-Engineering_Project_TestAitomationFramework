
package stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pages.CartPage;

public class CartSteps {
    
    CartPage cartPage = new CartPage();
    
    @Then("I should be on cart page")
    public void verifyCartPage() {
        Assert.assertTrue("Should be on cart page", cartPage.isOnCartPage());
        System.out.println(" On cart page");
    }
    
    @When("I remove product from cart")
    public void removeProductFromCart() {
        cartPage.removeFirstItemFromCart();
    }
    
    @When("I proceed to checkout")
    public void proceedToCheckout() {
        cartPage.clickCheckout();
    }
    
    @Then("cart should be empty")
    public void verifyCartEmpty() {
        Assert.assertTrue("Cart should be empty", cartPage.isCartEmpty());
        System.out.println(" Cart is empty");
    }
    
    @Then("cart should have {int} items")
    public void verifyCartItemCount(int expectedCount) {
        int actualCount = cartPage.getCartItemCount();
        Assert.assertEquals("Cart item count should match", expectedCount, actualCount);
        System.out.println(" Cart has " + actualCount + " items");
    }
}