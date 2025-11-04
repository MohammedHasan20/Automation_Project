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

public class TC_035 {
    protected static WebDriver driver;

    // Waits for full load and search bar in iframe
    private static void waitForPageLoad(WebDriver driver, WebDriverWait wait) {
        wait.until(webDriver -> ((JavascriptExecutor) webDriver)
            .executeScript("return document.readyState").equals("complete"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("s")));
    }

    // Switch to home iframe, wait for load
    private static void switchToIframe(WebDriver driver, WebDriverWait wait) {
        driver.switchTo().defaultContent();
        WebElement iframe = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//iframe[@id='framelive']")));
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

            // Step 2: Navigate and switch to iframe
            System.out.println("Navigating to website...");
            driver.get("https://demo.prestashop.com/#/en/front");
            switchToIframe(driver, wait);
            System.out.println("Iframe loaded.");

            // Step 3: Leave search empty and execute search
            WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("s")));
            searchInput.clear();
            searchInput.sendKeys(Keys.ENTER);
            System.out.println("Submitted empty search.");

            // Step 4: Verify proper message or product listing (accept either)
            boolean messageOrProducts = false;

            // Option 1: "Please enter a search keyword" message present
            try {
                WebElement msg = wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(text(),'Please enter a search keyword')]")));
                if (msg.isDisplayed()) {
                    System.out.println("Appropriate message displayed: " + msg.getText());
                    messageOrProducts = true;
                }
            } catch (Exception ignored) {}

            // Option 2: Product list shown (common fallback)
            if (!messageOrProducts) {
                try {
                    WebElement products = wait.until(ExpectedConditions.visibilityOfElementLocated(
                            By.cssSelector(".products-list, .products .h3, .product-title")));
                    if (products.isDisplayed()) {
                        System.out.println("All products shown for empty search.");
                        messageOrProducts = true;
                    }
                } catch (Exception ignored) {}
            }

            // Result & screenshot handling
            if (messageOrProducts) {
                System.out.println("Test Passed: Empty search showed appropriate message or all products.");
                testSuccessful = true;
            } else {
                System.out.println("Test Failed: No appropriate message or products list shown on empty search.");
                CaptureError.captureError(driver, "TC_035_EmptySearch");
            }
        } catch (Exception e) {
            System.out.println("Exception caught in TC_035: " + e.getMessage());
            CaptureError.captureError(driver, "TC_035_Exception");
        } finally {
            System.out.println("\n=== TEST CASE TC_035 FINAL RESULT ===");
            System.out.println("STATUS: " + (testSuccessful ? "PASSED" : "FAILED"));
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed Successfully.");
            }
        }
    }
}
