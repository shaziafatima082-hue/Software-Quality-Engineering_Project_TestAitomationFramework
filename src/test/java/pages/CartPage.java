
package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import managers.DriverManager;
import java.util.List;

public class CartPage {
    
    WebDriver driver;
    
    public CartPage() {
        this.driver = DriverManager.getDriver();
        PageFactory.initElements(driver, this);
    }
    
    @FindBy(className = "cart_item")
    List<WebElement> cartItems;
    
    @FindBy(id = "checkout")
    WebElement checkoutButton;
    
    @FindBy(css = "[data-test='checkout']")
    WebElement checkoutButtonAlt;
    
    @FindBy(className = "title")
    WebElement pageTitle;
    
    // Methods
    public boolean isOnCartPage() {
        return driver.getCurrentUrl().contains("cart") || 
               (pageTitle != null && pageTitle.getText().contains("Your Cart"));
    }
    
    public void removeFirstItemFromCart() {
        if (!cartItems.isEmpty()) {
            WebElement firstItem = cartItems.get(0);
            WebElement removeBtn = firstItem.findElement(org.openqa.selenium.By.cssSelector("button"));
            if (removeBtn.getText().equals("Remove")) {
                removeBtn.click();
                System.out.println("🗑️ Removed item from cart");
            }
        }
    }
    
    public boolean isCartEmpty() {
        try {
            return cartItems.isEmpty();
        } catch (Exception e) {
            return true;
        }
    }
    
    public int getCartItemCount() {
        try {
            return cartItems.size();
        } catch (Exception e) {
            return 0;
        }
    }
    
    public void clickCheckout() {
        try {
           
            checkoutButton.click();
            System.out.println(" Clicked checkout button");
        } catch (Exception e) {
            try {
                
                checkoutButtonAlt.click();
                System.out.println(" Clicked checkout button using alternative selector");
            } catch (Exception e2) {
              
                WebElement checkoutBtn = driver.findElement(org.openqa.selenium.By.xpath("//button[contains(text(), 'Checkout')]"));
                checkoutBtn.click();
                System.out.println(" Clicked checkout button using XPath");
            }
        }
    }
    
    public void continueShopping() {
        try {
            WebElement continueBtn = driver.findElement(org.openqa.selenium.By.id("continue-shopping"));
            continueBtn.click();
            System.out.println(" Continued shopping");
        } catch (Exception e) {
            System.out.println(" Continue shopping button not found");
        }
    }
}