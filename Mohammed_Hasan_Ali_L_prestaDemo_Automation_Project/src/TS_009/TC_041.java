package TS_009;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ErrorShotsCapture.CaptureError;

public class TC_041 {
    
    protected static WebDriver driver;

    public static void main(String[] args) {
        try {
            // Step 1 : Setup 
            // Browser Configuration
            System.setProperty("webdriver.chrome.driver", "C:\\Users\\rifat\\eclipse-workspace\\Automation_Project\\Driver\\chromedriver.exe");
            
            // Browser Initialization
            driver = new ChromeDriver();
            
            // Full screen
            driver.manage().window().maximize();
            
            // Implicit wait
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            
            // Step 2 : Navigate to the URL
            System.out.println("Navigating to website...");
            driver.get("https://demo.prestashop.com/#/en/front");
            
            // Step 3 : Wait for iframe to load
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
            System.out.println("Waiting for iframe to load...");
            WebElement iframe = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.id("framelive"))
            );
            
            // Switch to iframe
            driver.switchTo().frame(iframe);
            System.out.println("Switched to iframe successfully");
            
            // Step 4 : Verify “Contact us” link visibility
            Thread.sleep(3000); // small delay for content to load
            
            WebElement contactUsLink = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.xpath("//a[contains(text(),'Contact us')]"))
            );
            
            if (contactUsLink.isDisplayed()) {
                System.out.println("Test Passed: 'Contact us' link is visible in the header.");
            } else {
                System.out.println("Test Failed: 'Contact us' link not visible in the header.");
                CaptureError.captureError(driver, "TC_041");
            }
            
        } catch (Exception e) {
            System.out.println("Exception caught in TC_041: " + e.getMessage());
            // Capture screenshot for unexpected errors
            CaptureError.captureError(driver, "TC_041");
            
        } finally {
            // Step 5 : Always close browser
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed successfully.");
            }
        }
    }
}
