package TS_005;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import ErrorShotsCapture.CaptureError;

public class TC_022 {
    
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
            
            // Step 4: Click on store logo
            System.out.println("Clicking on the store logo...");
            WebElement logoLink = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='_desktop_logo']//a"))
            );
            
            logoLink.click();
            System.out.println("Logo clicked.");
            
            // Step 5: Verify we're still on home page
            String currentUrl = driver.getCurrentUrl();
            System.out.println("Current URL: " + currentUrl);
            
            if (currentUrl.contains("/en/front")) {
                System.out.println("TEST PASSED : Logo is clickable and functional");
            } else {
                System.out.println("TEST FAILED : Logo click didn't work as expected");
                CaptureError.captureError(driver, "TC_022");
            }
            
        } catch (Exception e) {
            System.out.println("TEST FAILED : Exception caught in TC_022: " + e.getMessage());
            CaptureError.captureError(driver, "TC_022");
        } finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed successfully");
            }
        }
    }
}