package TS_009;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ErrorShotsCapture.CaptureError;

public class TC_050 {

    protected static WebDriver driver;

    public static void main(String[] args) {
        try {
            // Step 1: Browser setup
            System.setProperty("webdriver.chrome.driver",
                    "C:\\Users\\rifat\\eclipse-workspace\\Automation_Project\\Driver\\chromedriver.exe");

            driver = new ChromeDriver();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

            // Test for different screen sizes
            Dimension[] screenSizes = {
                new Dimension(1920, 1080),  // Desktop
                new Dimension(768, 1024),   // Tablet
                new Dimension(375, 667)     // Mobile
            };

            String[] deviceNames = {"Desktop", "Tablet", "Mobile"};
            boolean allTestsPassed = true;

            for (int i = 0; i < screenSizes.length; i++) {
                System.out.println("\n=== Testing on " + deviceNames[i] + " (" + screenSizes[i].width + "x" + screenSizes[i].height + ") ===");

                // Step 2: Set screen size and navigate
                driver.manage().window().setSize(screenSizes[i]);
                driver.get("https://demo.prestashop.com/#/en/front");
                Thread.sleep(3000);

                // Wait for iframe and switch to it
                WebElement iframe = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("framelive")));
                driver.switchTo().frame(iframe);

                // Step 3: Verify Contact us link visibility
                WebElement contactUsLink = wait.until(ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//a[contains(text(),'Contact us')]")));
                
                boolean isVisible = contactUsLink.isDisplayed();
                boolean isEnabled = contactUsLink.isEnabled();
                
                System.out.println("Contact us link visible: " + isVisible);
                System.out.println("Contact us link enabled: " + isEnabled);

                // Step 4: Verify functionality by clicking
                if (isVisible && isEnabled) {
                    contactUsLink.click();
                    System.out.println("Clicked Contact us link");
                    
                    // Verify navigation to contact page
                    WebElement contactHeader = wait.until(ExpectedConditions.presenceOfElementLocated(
                            By.xpath("//h1[contains(text(),'Contact us')]")));
                    
                    if (contactHeader.isDisplayed()) {
                        System.out.println("✅ " + deviceNames[i] + ": Contact us link working correctly");
                        
                        // Go back to home page for next test
                        driver.navigate().back();
                        Thread.sleep(2000);
                        
                        // Switch back to iframe
                        iframe = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("framelive")));
                        driver.switchTo().frame(iframe);
                    } else {
                        System.out.println("❌ " + deviceNames[i] + ": Contact page not loaded");
                        allTestsPassed = false;
                    }
                } else {
                    System.out.println("❌ " + deviceNames[i] + ": Contact us link not accessible");
                    allTestsPassed = false;
                }
            }

            // Step 5: Final verification
            if (allTestsPassed) {
                System.out.println("\nTest Passed: Contact us link accessible on all devices.");
            } else {
                System.out.println("\nTest Failed: Contact us link not accessible on all devices.");
                CaptureError.captureError(driver, "TC_050");
            }

        } catch (Exception e) {
            System.out.println("Exception caught in TC_050: " + e.getMessage());
            e.printStackTrace();
            CaptureError.captureError(driver, "TC_050");
        } finally {
            // Close browser
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed successfully.");
            }
        }
    }
}