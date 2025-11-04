package TS_008;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

// We assume CaptureError is available or replaced with a mock implementation for demonstration
// The actual screenshot utility class implementation must exist outside this file in a real project.

public class TC_037 {
    protected static WebDriver driver;

    // --- Mock CaptureError Class (Replace with your actual implementation) ---
    private static class CaptureError {
        public static void captureError(WebDriver driver, String testCaseName) {
            System.err.println("Error captured for: " + testCaseName);
        }
    }
    // ------------------------------------------------------------------------

    private static void waitForPageLoad(WebDriver driver, WebDriverWait wait) {
        // Wait for document readiness
        wait.until(webDriver -> ((JavascriptExecutor)webDriver)
            .executeScript("return document.readyState").equals("complete"));
        
        // Wait for a known element (like the search bar) inside the iframe to be visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("s")));
    }

    private static void switchToIframe(WebDriver driver, WebDriverWait wait) {
        // Switch to main content before trying to find the iframe
        driver.switchTo().defaultContent(); 
        
        WebElement iframe = wait.until(
            ExpectedConditions.presenceOfElementLocated(By.xpath("//iframe[@id='framelive']")
        ));
        driver.switchTo().frame(iframe);
        
        // Wait for the content inside the frame to finish loading
        waitForPageLoad(driver, wait);
    }

    public static void main(String[] args) {
        boolean testSuccessful = false;

        try {
            System.setProperty("webdriver.chrome.driver", "C:\\Users\\rifat\\eclipse-workspace\\Automation_Project\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

            // Step 1: Navigate to site and switch to iframe
            System.out.println("Navigating to site and switching to iframe...");
            driver.get("https://demo.prestashop.com/#/en/front");
            switchToIframe(driver, wait);

            System.out.println("Test Step: Trying multiple XPath methods for 'Clothes' category link.");

            // 1. XPath using the visible text (most robust)
            WebElement byTextContains = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//a[contains(text(), 'Clothes')]")
            ));
            System.out.println("Located 1. 'Clothes' by contains(text()): " + byTextContains.getText().trim());

            // 2. XPath using the specific ID of the parent <li> (reliable if ID is static)
            WebElement byIdAndChildA = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//li[@id='category-3']/a")
            ));
            System.out.println("Located 2. 'Clothes' by li[@id='category-3']/a: " + byIdAndChildA.getText().trim());

            // 3. XPath using the exact href attribute (reliable if URL is static)
            WebElement byHref = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//a[@href='https://massive-respect.demo.prestashop.com/en/3-clothes']")
            ));
            System.out.println("Located 3. 'Clothes' by exact href: " + byHref.getText().trim());

            // 4. XPath using the class and text (good combination)
            WebElement byClassAndText = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//a[@class='dropdown-item' and contains(text(), 'Clothes')]")
            ));
            System.out.println("Located 4. 'Clothes' by class and contains(text()): " + byClassAndText.getText().trim());

            // Verification: Check if all four references point to a displayed element
            if (byTextContains.isDisplayed() && byIdAndChildA.isDisplayed() && 
                byHref.isDisplayed() && byClassAndText.isDisplayed()) {
                System.out.println("Test Passed: All four XPath approaches successfully located and verified the 'Clothes' category link.");
                testSuccessful = true;
            } else {
                System.out.println("Test Failed: Not all XPath locate 'Clothes' category as expected or some were not displayed.");
                CaptureError.captureError(driver, "TC_037_ClothesCategory_XPath");
            }
        } catch (Exception e) {
            System.err.println("--- FATAL EXCEPTION CAUGHT IN TC_037 ---");
            System.err.println("Exception: " + e.getMessage());
            e.printStackTrace();
            CaptureError.captureError(driver, "TC_037_Exception");
            
        } finally {
            System.out.println("\n=== TEST CASE TC_037 FINAL RESULT ===");
            System.out.println("STATUS: " + (testSuccessful ? "PASSED" : "FAILED"));
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed Successfully.");
            }
        }
    }
}