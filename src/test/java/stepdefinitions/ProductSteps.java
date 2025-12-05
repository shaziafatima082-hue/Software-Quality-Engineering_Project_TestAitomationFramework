
package stepdefinitions;

import io.cucumber.java.en.When;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import pages.ProductsPage;
import pages.LoginPage;
import managers.DriverManager;

public class ProductSteps {
    
    ProductsPage productsPage = new ProductsPage();
    LoginPage loginPage = new LoginPage();
    @Given("I am logged in as {string}")
    public void loginAsUser(String username) {
        DriverManager.getDriver().get("https://www.saucedemo.com");
        loginPage.enterUsername(username);
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
        Assert.assertTrue("Should be on products page", productsPage.isOnProductsPage());
        System.out.println(" Logged in as: " + username);
    }
    
    @When("I add first product to cart")
    public void addFirstProductToCart() {
        productsPage.addFirstProductToCart();
    }
    
    @When("I add product {string} to cart")
    public void addProductToCart(String productName) {
        productsPage.addProductToCartByName(productName);
    }
    
    @When("I remove first product from cart")
    public void removeFirstProductFromCart() {
        productsPage.removeFirstProductFromCart();
    }
    
    @When("I go to cart page")
    public void goToCartPage() {
        productsPage.clickCartIcon();
    }
    
    @When("I sort products by {string}")
    public void sortProducts(String sortOption) {
        productsPage.selectSortOption(sortOption);
    }
    
    @Then("cart badge should show {string}")
    public void verifyCartBadge(String expectedCount) {
        String actualCount = productsPage.getCartItemCount();
        Assert.assertEquals("Cart count should match", expectedCount, actualCount);
        System.out.println(" Cart badge verified: " + actualCount);
    }
    
    @Then("I should be on products page")
    public void verifyProductsPage() {
        Assert.assertTrue("Should be on products page", productsPage.isOnProductsPage());
        System.out.println(" On products page");
    }
}