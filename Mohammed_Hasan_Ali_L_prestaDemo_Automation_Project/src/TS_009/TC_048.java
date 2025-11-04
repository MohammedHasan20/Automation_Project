package TS_009;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ErrorShotsCapture.CaptureError;

public class TC_048 {

    protected static WebDriver driver;

    public static void main(String[] args) {
        try {
            // Step 1: Browser setup
            System.setProperty("webdriver.chrome.driver",
                    "C:\\Users\\rifat\\eclipse-workspace\\Automation_Project\\Driver\\chromedriver.exe");

            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

            // Step 2: Navigate to application URL (Home page)
            System.out.println("Navigating to website home page...");
            driver.get("https://demo.prestashop.com/#/en/front");
            
            // Wait for iframe and switch to it
            WebElement iframe = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("framelive")));
            driver.switchTo().frame(iframe);

            // Step 3: Go to contact page
            WebElement contactUsLink = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Contact us')]")));
            contactUsLink.click();
            System.out.println("Clicked on 'Contact us' link");

            // Wait for contact page to load
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//h1[contains(text(),'Contact us')]")));
            System.out.println("Contact page loaded");

            // Step 4: Click browser back button
            driver.navigate().back();
            System.out.println("Clicked back button");

            // Wait for home page to load again
            Thread.sleep(3000);
            
            // Switch back to iframe
            iframe = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("framelive")));
            driver.switchTo().frame(iframe);

            // Step 5: Verify return to home page
            boolean isHomePage = false;
            
            // Check URL
            String currentUrl = driver.getCurrentUrl();
            if (currentUrl.contains("/front")) {
                isHomePage = true;
            }
            
            // Check home page element
            try {
                WebElement contactLink = driver.findElement(By.xpath("//a[contains(text(),'Contact us')]"));
                if (contactLink.isDisplayed()) {
                    isHomePage = true;
                }
            } catch (Exception e) {
                // Element not found
            }

            // Final result
            if (isHomePage) {
                System.out.println("✅ Test Passed: Back button returned to home page successfully.");
            } else {
                System.out.println("❌ Test Failed: Back button did not return to home page.");
                CaptureError.captureError(driver, "TC_048");
            }

        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
            CaptureError.captureError(driver, "TC_048");
        } finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed.");
            }
        }
    }
}