package TS_009;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ErrorShotsCapture.CaptureError;

public class TC_042 {

    protected static WebDriver driver;

    public static void main(String[] args) {
        try {
            // Step 1: Setup
            System.setProperty("webdriver.chrome.driver", "C:\\Users\\rifat\\eclipse-workspace\\Automation_Project\\Driver\\chromedriver.exe");

            // Browser initialization
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            // Step 2: Navigate to URL
            System.out.println("Navigating to website...");
            driver.get("https://demo.prestashop.com/#/en/front");

            // Step 3: Wait for iframe to load
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
            System.out.println("Waiting for iframe to load...");
            WebElement iframe = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.id("framelive"))
            );

            // Switch to iframe
            driver.switchTo().frame(iframe);
            System.out.println("Switched to iframe successfully");

            // Step 4: Verify “Contact us” link positioning
            Thread.sleep(3000); // small delay for content load
            WebElement contactUsLink = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.xpath("//a[contains(text(),'Contact us')]"))
            );

            // Get element location and size
            Point position = contactUsLink.getLocation();
            int x = position.getX();
            int y = position.getY();

            System.out.println("‘Contact us’ link position - X: " + x + ", Y: " + y);

            // Step 5: Basic positioning validation (adjust threshold as per layout)
            if (y < 200 && x > 800) { 
                System.out.println("Test Passed: 'Contact us' link is properly positioned in the header.");
            } else {
                System.out.println("Test Failed: 'Contact us' link alignment incorrect in the header.");
                CaptureError.captureError(driver, "TC_042");
            }

        } catch (Exception e) {
            System.out.println("Exception caught in TC_042: " + e.getMessage());
            CaptureError.captureError(driver, "TC_042");
        } finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed successfully.");
            }
        }
    }
}
