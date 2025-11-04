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

public class TC_032 {
    protected static WebDriver driver;

    // Waits for page load and search bar inside iframe
    private static void waitForPageLoad(WebDriver driver, WebDriverWait wait) {
        wait.until(webDriver -> ((JavascriptExecutor) webDriver)
            .executeScript("return document.readyState").equals("complete"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("s")));
    }

    // Switch to correct iframe and wait for loaded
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
            // Step 1: Setup browser
            System.setProperty("webdriver.chrome.driver", "C:\\Users\\rifat\\eclipse-workspace\\Automation_Project\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

            // Step 2: Navigate to PrestaShop demo site
            System.out.println("Navigating to website...");
            driver.get("https://demo.prestashop.com/#/en/front");

            // Step 3: Switch to iframe and wait for loaded
            System.out.println("Switching to iframe...");
            switchToIframe(driver, wait);
            System.out.println("Iframe loaded and page ready.");

            // Step 4: Check search input field and verify placeholder
            WebElement searchInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("s"))
            );
            String actualPlaceholder = searchInput.getAttribute("placeholder");
            System.out.println("Found search input placeholder: '" + actualPlaceholder + "'");

            if ("Search our catalog".equals(actualPlaceholder)) {
                System.out.println("Test Passed: Search bar displayed correct placeholder.");
                testSuccessful = true;
            } else {
                System.out.println("Test Failed: Expected placeholder 'Search our catalog' but found: '" + actualPlaceholder + "'");
                CaptureError.captureError(driver, "TC_032_SearchBarPlaceholder");
            }
        } catch (Exception e) {
            System.out.println("Exception caught in TC_032: " + e.getMessage());
            CaptureError.captureError(driver, "TC_032_Exception");
        } finally {
            System.out.println("\n=== TEST CASE TC_032 FINAL RESULT ===");
            System.out.println("STATUS: " + (testSuccessful ? "PASSED" : "FAILED"));
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed Successfully.");
            }
        }
    }
}
