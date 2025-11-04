package TS_007;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import ErrorShotsCapture.CaptureError;

public class TC_033 {
    protected static WebDriver driver;

    // Waits for page and search bar
    private static void waitForPageLoad(WebDriver driver, WebDriverWait wait) {
        wait.until(webDriver -> ((JavascriptExecutor) webDriver)
            .executeScript("return document.readyState").equals("complete"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("s")));
    }

    // Switches to iframe, waits for full load
    private static void switchToIframe(WebDriver driver, WebDriverWait wait) {
        driver.switchTo().defaultContent();
        WebElement iframe = wait.until(
            ExpectedConditions.presenceOfElementLocated(By.xpath("//iframe[@id='framelive']"))
        );
        driver.switchTo().frame(iframe);
        waitForPageLoad(driver, wait);
    }

    public static void main(String[] args) {
        boolean testSuccessful = false;
        try {
            // Step 1: Setup
            System.setProperty("webdriver.chrome.driver", "C:\\Users\\rifat\\eclipse-workspace\\Automation_Project\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

            // Step 2: Navigate
            System.out.println("Navigating to website...");
            driver.get("https://demo.prestashop.com/#/en/front");

            // Step 3: Switch to iframe and wait for search bar
            System.out.println("Switching to iframe...");
            switchToIframe(driver, wait);
            System.out.println("Iframe loaded.");

            // Step 4: Locate Search Bar
            WebElement searchInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("s"))
            );

            // Step 5: Locate Search Icon within the search form/header
            // The search icon is typically a <button> with class "search"
            // or a magnifier icon inside
            WebElement searchIcon = null;
            try {
                // Preferred: Find button with type 'submit' inside search form
                searchIcon = searchInput.findElement(By.xpath("./ancestor::form//button[@type='submit']"));
            } catch (Exception e) {
                // Alternative: Generic way - look for <button> or <i> as icon
                searchIcon = driver.findElement(By.cssSelector("button[type='submit'].search"));
            }

            if (searchIcon != null && searchIcon.isDisplayed()) {
                System.out.println("Test Passed: Search icon is visible.");
                testSuccessful = true;
            } else {
                System.out.println("Test Failed: Search icon not visible.");
                CaptureError.captureError(driver, "TC_033_SearchIconVisible");
            }

        } catch (Exception e) {
            System.out.println("Exception caught in TC_033: " + e.getMessage());
            CaptureError.captureError(driver, "TC_033_Exception");
        } finally {
            System.out.println("\n=== TEST CASE TC_033 FINAL RESULT ===");
            System.out.println("STATUS: " + (testSuccessful ? "PASSED" : "FAILED"));
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed Successfully.");
            }
        }
    }
}
