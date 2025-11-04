package TS_009;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ErrorShotsCapture.CaptureError;

public class TC_046 {

    protected static WebDriver driver;

    public static void main(String[] args) {
        try {
            // Step 1: Browser setup
            System.setProperty("webdriver.chrome.driver",
                    "C:\\Users\\rifat\\eclipse-workspace\\Automation_Project\\Driver\\chromedriver.exe");

            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            // Step 2: Navigate to application URL
            System.out.println("Navigating to website...");
            driver.get("https://demo.prestashop.com/#/en/front");

            // Step 3: Wait for iframe to load and switch to it
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
            System.out.println("Waiting for iframe to load...");
            WebElement iframe = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("framelive")));
            driver.switchTo().frame(iframe);
            System.out.println("Switched to iframe successfully.");

            // Step 4: Click on "Contact us" link
            Thread.sleep(3000); // small delay for iframe content to load
            WebElement contactUsLink = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Contact us')]")));
            contactUsLink.click();
            System.out.println("Clicked on 'Contact us' link.");

            // Step 5: Wait for URL to change and verify it contains contact page path
            System.out.println("Waiting for URL to change...");
            wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/front")));
            
            // Get current URL after navigation
            String currentUrl = driver.getCurrentUrl();
            System.out.println("Current URL: " + currentUrl);

            // Step 6: Verify URL contains "/contact" or similar contact page path
            boolean urlVerified = false;
            
            // Check for various possible contact page URL patterns
            if (currentUrl.contains("/contact")) {
                urlVerified = true;
            } else if (currentUrl.contains("contact-us")) {
                urlVerified = true;
            } else if (currentUrl.contains("contact")) {
                urlVerified = true;
            } else {
                // Additional check for any URL pattern that indicates contact page
                String[] contactPatterns = {"contact", "customer-service", "support"};
                for (String pattern : contactPatterns) {
                    if (currentUrl.toLowerCase().contains(pattern)) {
                        urlVerified = true;
                        break;
                    }
                }
            }

            // Step 7: Final verification
            if (urlVerified) {
                System.out.println("✅ Test Passed: URL successfully changed to contact page specific path.");
                System.out.println("✅ Actual URL: " + currentUrl);
            } else {
                System.out.println("❌ Test Failed: URL did not change to contact page specific path.");
                System.out.println("❌ Expected: URL containing '/contact' or similar contact page path");
                System.out.println("❌ Actual: " + currentUrl);
                CaptureError.captureError(driver, "TC_046");
            }

        } catch (Exception e) {
            System.out.println("Exception caught in TC_046: " + e.getMessage());
            e.printStackTrace();
            CaptureError.captureError(driver, "TC_046");
        } finally {
            // Step 8: Close browser
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed successfully.");
            }
        }
    }
}