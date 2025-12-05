package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import managers.DriverManager;

public class LoginPage {
    
    WebDriver driver;
    
    public LoginPage() {
        this.driver = DriverManager.getDriver();
        PageFactory.initElements(driver, this);
    }
    
    // Web Elements
    @FindBy(id = "user-name")
    WebElement usernameField;
    
    @FindBy(id = "password")
    WebElement passwordField;
    
    @FindBy(id = "login-button")
    WebElement loginButton;
    
    @FindBy(className = "error-message-container")
    WebElement errorMessage;
    
    // Methods
    public void enterUsername(String username) {
        usernameField.clear();
        usernameField.sendKeys(username);
        System.out.println("📝 Entered username: " + username);
    }
    
    public void enterPassword(String password) {
        passwordField.clear();
        passwordField.sendKeys(password);
        System.out.println("📝 Entered password: " + password);
    }
    
    public void clickLogin() {
        loginButton.click();
        System.out.println("🖱️ Clicked login button");
    }
    
    public boolean isErrorMessageDisplayed() {
        return errorMessage.isDisplayed();
    }
    
    public boolean isLoginSuccessful() {
        return driver.getCurrentUrl().contains("inventory");
    }
}