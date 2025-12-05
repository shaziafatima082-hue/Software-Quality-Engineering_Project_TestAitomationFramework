
package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import managers.DriverManager;

public class CheckoutPage {
    
    WebDriver driver;
    
    public CheckoutPage() {
        this.driver = DriverManager.getDriver();
        PageFactory.initElements(driver, this);
    }
    
    @FindBy(id = "first-name")
    WebElement firstNameField;
    
    @FindBy(id = "last-name")
    WebElement lastNameField;
    
    @FindBy(id = "postal-code")
    WebElement zipCodeField;
    
    @FindBy(id = "continue")
    WebElement continueButton;
    
    @FindBy(id = "finish")
    WebElement finishButton;
    
    @FindBy(className = "complete-header")
    WebElement confirmationMessage;
    
    @FindBy(className = "error-message-container")
    WebElement errorMessage;
    
    // Methods
    public void enterFirstName(String firstName) {
        firstNameField.clear();
        firstNameField.sendKeys(firstName);
    }
    
    public void enterLastName(String lastName) {
        lastNameField.clear();
        lastNameField.sendKeys(lastName);
    }
    
    public void enterZipCode(String zipCode) {
        zipCodeField.clear();
        zipCodeField.sendKeys(zipCode);
    }
    
    public void clickContinue() {
        continueButton.click();
        System.out.println(" Clicked continue in checkout");
    }
    
    public void clickFinish() {
        finishButton.click();
        System.out.println(" Clicked finish order");
    }
    
    public void fillCheckoutInfo(String firstName, String lastName, String zipCode) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterZipCode(zipCode);
        System.out.println(" Filled checkout info: " + firstName + " " + lastName + " " + zipCode);
    }
    
    public boolean isOrderConfirmed() {
        try {
            return confirmationMessage.isDisplayed() && 
                   confirmationMessage.getText().contains("THANK YOU");
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isErrorMessageDisplayed() {
        try {
            return errorMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isOnCheckoutPage() {
        return driver.getCurrentUrl().contains("checkout");
    }
}