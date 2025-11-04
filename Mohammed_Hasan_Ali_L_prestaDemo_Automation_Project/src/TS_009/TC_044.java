package TS_009;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ErrorShotsCapture.CaptureError;

public class TC_044 {

    protected static WebDriver driver;

    public static void main(String[] args) {
        try {
            // Step 1: Setup
            System.setProperty("webdriver.chrome.driver",
                "C:\\Users\\rifat\\eclipse-workspace\\Automation_Project\\Driver\\chromedriver.exe");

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

            // Step 4: Locate and click “Contact us” link
            Thread.sleep(3000); // Allow initial content to load
            WebElement contactUsLink = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Contact us')]"))
            );

            System.out.println("Clicking on 'Contact us' link...");
            long startTime = System.currentTimeMillis(); // Start timing
            contactUsLink.click();

            // Step 5: Wait until Contact Us page fully loads
            WebElement contactHeader = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.xpath("//h1[contains(text(),'Contact us')]"))
            );
            long endTime = System.currentTimeMillis(); // End timing

            // Calculate load duration
            long loadTime = endTime - startTime;
            double seconds = loadTime / 1000.0;
            System.out.println("Page load time: " + seconds + " seconds");

            // Step 6: Validate load time
            if (contactHeader.isDisplayed() && seconds <= 5.0) {
                System.out.println("Test Passed: Contact Us page loaded completely within 5 seconds.");
            } else {
                System.out.println("Test Failed: Contact Us page took longer than expected (" + seconds + "s).");
                CaptureError.captureError(driver, "TC_044");
            }

        } catch (Exception e) {
            System.out.println("Exception caught in TC_044: " + e.getMessage());
            CaptureError.captureError(driver, "TC_044");
        } finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed successfully.");
            }
        }
    }
}
