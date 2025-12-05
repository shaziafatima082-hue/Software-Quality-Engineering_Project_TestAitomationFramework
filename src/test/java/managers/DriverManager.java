package managers;  

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;

public class DriverManager {
    private static WebDriver driver;
    
    public static WebDriver getDriver() {
        if (driver == null) {
            System.out.println(" Initializing Chrome Driver...");
            WebDriverManager.chromedriver().setup();
            
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--remote-allow-origins=*");
            options.addArguments("--start-maximized");
            options.addArguments("--disable-notifications");
            
            driver = new ChromeDriver(options);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            System.out.println(" Chrome Driver initialized successfully!");
        }
        return driver;
    }
    
    public static void quitDriver() {
        if (driver != null) {
            System.out.println(" Closing browser...");
            driver.quit();
            driver = null;
            System.out.println(" Browser closed successfully!");
        }
    }
    
    // Screenshot method
    public static byte[] takeScreenshot() {
        if (driver != null) {
            return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        }
        return new byte[0];
    }

    
    // Additional utility methods
    public static void navigateTo(String url) {
        getDriver().get(url);
        System.out.println(" Navigated to: " + url);
    }
    
    public static String getCurrentUrl() {
        return getDriver().getCurrentUrl();
    }
    
    public static String getPageTitle() {
        return getDriver().getTitle();
    }
}