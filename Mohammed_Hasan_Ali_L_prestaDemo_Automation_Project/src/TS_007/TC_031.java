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

public class TC_031 {

    protected static WebDriver driver;

    // Wait for page load completion using document.readyState and search input visible
    private static void waitForPageLoad(WebDriver driver, WebDriverWait wait) {
        wait.until(webDriver -> ((JavascriptExecutor) webDriver)
            .executeScript("return document.readyState").equals("complete"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("s")));
    }

    // Switch to the correct iframe and wait for its full load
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

            // Step 2: Navigate to application URL
            System.out.println("Navigating to website...");
            driver.get("https://demo.prestashop.com/#/en/front");

            // Step 3: Switch to iframe
            System.out.println("Switching to iframe and waiting for home page to load...");
            switchToIframe(driver, wait);
            System.out.println("Switched to iframe and home page fully loaded.");

            // Step 4: Verify search bar is present and visible in header with correct placeholder
            WebElement searchInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("s"))
            );
            String placeholderText = searchInput.getAttribute("placeholder");
            System.out.println("Search input placeholder found: '" + placeholderText + "'");

            if (searchInput.isDisplayed() && "Search our catalog".equals(placeholderText)) {
                System.out.println("Test Passed: Search bar with correct placeholder is visible.");
                testSuccessful = true;
            } else {
                System.out.println("Test Failed: Search bar is missing or placeholder is incorrect.");
                CaptureError.captureError(driver, "TC_031_SearchBarVisibility");
            }
        } catch (Exception e) {
            System.out.println("Exception caught in TC_031: " + e.getMessage());
            CaptureError.captureError(driver, "TC_031_Exception");
        } finally {
            System.out.println("\n=== TEST CASE TC_031 FINAL RESULT ===");
            System.out.println("STATUS: " + (testSuccessful ? "PASSED" : "FAILED"));
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed Successfully.");
            }
        }
    }
}
