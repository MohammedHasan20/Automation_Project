package TS_007;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import ErrorShotsCapture.CaptureError;

public class TC_034 {
    protected static WebDriver driver;

    // Helper: Waits for full page load & search bar
    private static void waitForPageLoad(WebDriver driver, WebDriverWait wait) {
        wait.until(webDriver -> ((JavascriptExecutor) webDriver)
            .executeScript("return document.readyState").equals("complete"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("s")));
    }

    // Helper: Switch to iframe and wait for load
    private static void switchToIframe(WebDriver driver, WebDriverWait wait) {
        driver.switchTo().defaultContent();
        WebElement iframe = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//iframe[@id='framelive']")));
        driver.switchTo().frame(iframe);
        waitForPageLoad(driver, wait);
    }

    public static void main(String[] args) {
        boolean testSuccessful = false;
        String productName = "Hummingbird Printed T-Shirt"; // Or "Dress"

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

            // Step 3: Switch to iframe and wait
            System.out.println("Switching to iframe...");
            switchToIframe(driver, wait);
            System.out.println("Iframe loaded.");

            // Step 4: Locate search input & check placeholder text
            WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("s")));
            String placeholder = searchInput.getAttribute("placeholder");
            System.out.println("Found placeholder on search: '" + placeholder + "'");
            if (!"Search our catalog".equals(placeholder)) {
                System.out.println("Test Failed: Incorrect placeholder text for search bar.");
                CaptureError.captureError(driver, "TC_034_SearchPlaceholder");
                return;
            }

            // Step 5: Enter product name and submit search (with Enter key)
            searchInput.clear();
            searchInput.sendKeys(productName);
            searchInput.sendKeys(Keys.ENTER);
            System.out.println("Triggered search for: " + productName);

            // Step 6: Wait for results page & check expected product/result
            By resultsSelector = By.cssSelector(".product-title, .product-description, .products .h3");
            wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".products-list .product, .product-title, .products .h3")),
                ExpectedConditions.textToBePresentInElementLocated(By.cssSelector("span.search"), productName)
            ));

            String pageSource = driver.getPageSource();
            if (pageSource.contains(productName) || pageSource.toLowerCase().contains("dress")) {
                System.out.println("Test Passed: Relevant search results displayed for product name '" + productName + "'");
                testSuccessful = true;
            } else {
                System.out.println("Test Failed: No relevant search result for product name.");
                CaptureError.captureError(driver, "TC_034_SearchResult");
            }
        } catch (Exception e) {
            System.out.println("Exception caught in TC_034: " + e.getMessage());
            CaptureError.captureError(driver, "TC_034_Exception");
        } finally {
            System.out.println("\n=== TEST CASE TC_034 FINAL RESULT ===");
            System.out.println("STATUS: " + (testSuccessful ? "PASSED" : "FAILED"));
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed Successfully.");
            }
        }
    }
}
