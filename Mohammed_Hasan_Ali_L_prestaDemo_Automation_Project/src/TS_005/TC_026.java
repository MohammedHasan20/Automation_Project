package TS_005;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import ErrorShotsCapture.CaptureError;

public class TC_026 {
    
    protected static WebDriver driver;

    public static void main(String[] args) {
        
        try {
            // Step 1: Setup
            System.setProperty("webdriver.chrome.driver", "C:\\Users\\rifat\\eclipse-workspace\\Automation_Project\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            
            // Step 2: Navigate to the application URL
            System.out.println("Navigating to application URL...");
            driver.get("https://demo.prestashop.com/#/en/front");
            
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
            
            // Step 3: Switch to iframe
            System.out.println("Switching to iframe...");
            WebElement iframe = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.xpath("//iframe[@id='framelive']"))
            );
            driver.switchTo().frame(iframe);
            System.out.println("Switched to iframe successfully.");
            
            Thread.sleep(3000);
            
            // Step 4: Click cart icon
            System.out.println("Clicking cart icon...");
            WebElement cartIcon = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@class, 'cart')]"))
            );
            cartIcon.click();
            System.out.println("Cart icon clicked.");
            
            // Step 5: Verify cart preview opens
            System.out.println("Verifying cart preview opens...");
            WebElement cartPreview = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[contains(@class, 'cart-preview')] | //div[contains(@class, 'cart-dropdown')] | //div[contains(@class, 'shopping-cart')]")
                )
            );
            
            if (cartPreview.isDisplayed()) {
                System.out.println("TEST PASSED : Cart summary/dropdown opened successfully");
            } else {
                System.out.println("TEST FAILED : Cart preview did not open");
                CaptureError.captureError(driver, "TC_026");
            }
            
        } catch (Exception e) {
            System.out.println("TEST FAILED : Exception caught in TC_023: " + e.getMessage());
            CaptureError.captureError(driver, "TC_026");
        } finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed successfully");
            }
        }
    }
}