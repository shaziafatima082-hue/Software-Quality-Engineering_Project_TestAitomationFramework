
package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import managers.DriverManager;
import java.util.List;

public class ProductsPage {
    
    WebDriver driver;
    
    public ProductsPage() {
        this.driver = DriverManager.getDriver();
        PageFactory.initElements(driver, this);
    }
    
    @FindBy(className = "inventory_item")
    List<WebElement> products;
    
    @FindBy(className = "shopping_cart_link")
    WebElement cartIcon;
    
    @FindBy(className = "shopping_cart_badge")
    WebElement cartBadge;
    
    @FindBy(className = "product_sort_container")
    WebElement sortDropdown;
    
    // Methods
    public void addFirstProductToCart() {
        if (!products.isEmpty()) {
            WebElement firstProduct = products.get(0);
            WebElement addToCartBtn = firstProduct.findElement(org.openqa.selenium.By.cssSelector("button"));
            addToCartBtn.click();
            System.out.println(" Added first product to cart");
        }
    }
    
    public void addProductToCartByName(String productName) {
        for (WebElement product : products) {
            WebElement nameElement = product.findElement(org.openqa.selenium.By.cssSelector(".inventory_item_name"));
            if (nameElement.getText().equals(productName)) {
                WebElement addToCartBtn = product.findElement(org.openqa.selenium.By.cssSelector("button"));
                addToCartBtn.click();
                System.out.println(" Added product to cart: " + productName);
                break;
            }
        }
    }
    
    public void removeFirstProductFromCart() {
        if (!products.isEmpty()) {
            WebElement firstProduct = products.get(0);
            WebElement removeBtn = firstProduct.findElement(org.openqa.selenium.By.cssSelector("button"));
            if (removeBtn.getText().equals("Remove")) {
                removeBtn.click();
                System.out.println(" Removed product from cart");
            }
        }
    }
    
    public void clickCartIcon() {
        cartIcon.click();
        System.out.println(" Clicked cart icon");
    }
    
    public String getCartItemCount() {
        try {
            return cartBadge.getText();
        } catch (Exception e) {
            return "0";
        }
    }
    
    public boolean isOnProductsPage() {
        return driver.getCurrentUrl().contains("inventory");
    }
    
    public void selectSortOption(String option) {
        sortDropdown.click();
        WebElement optionElement = driver.findElement(org.openqa.selenium.By.cssSelector("option[value='" + option + "']"));
        optionElement.click();
        System.out.println(" Sorted products by: " + option);
    }
}