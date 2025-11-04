package TS_009;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ErrorShotsCapture.CaptureError;

public class TC_043 {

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

            // Step 4: Locate and click on “Contact us” link
            Thread.sleep(3000); // small delay for content load
            WebElement contactUsLink = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Contact us')]"))
            );
            contactUsLink.click();
            System.out.println("Clicked on 'Contact us' link");

            // Step 5: Verify redirection to contact page
            WebElement contactPageHeader = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.xpath("//h1[contains(text(),'Contact us')]"))
            );

            if (contactPageHeader.isDisplayed()) {
                System.out.println("Test Passed: Successfully redirected to Contact Us page.");
            } else {
                System.out.println("Test Failed: Redirection to Contact Us page unsuccessful.");
                CaptureError.captureError(driver, "TC_043");
            }

        } catch (Exception e) {
            System.out.println("Exception caught in TC_043: " + e.getMessage());
            CaptureError.captureError(driver, "TC_043");
        } finally {
            // Step 6: Close the browser
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed successfully.");
            }
        }
    }
}
