
package hooks;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
// Import DriverManager correctly
import managers.DriverManager;

public class Hooks {
    
    @Before
    public void setUp(Scenario scenario) {
        System.out.println("========================================");
        System.out.println(" STARTING TEST: " + scenario.getName());
        System.out.println("========================================");
    }
    
    @After
    public void tearDown(Scenario scenario) {
        System.out.println("========================================");
        
        // Screenshot on failure
        if (scenario.isFailed()) {
            try {
                System.out.println(" Capturing screenshot for failed test...");
                byte[] screenshot = ((TakesScreenshot) DriverManager.getDriver())
                        .getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", "Failed Test Screenshot");
                System.out.println(" Screenshot captured successfully");
            } catch (Exception e) {
                System.out.println(" Could not capture screenshot: " + e.getMessage());
            }
        }
        
        // Test status
        if (scenario.isFailed()) {
            System.out.println(" TEST FAILED: " + scenario.getName());
        } else {
            System.out.println(" TEST PASSED: " + scenario.getName());
        }
        
        System.out.println(" ENDING TEST: " + scenario.getName());
        System.out.println("========================================");
        
        // Browser close
        DriverManager.quitDriver();
    }
}