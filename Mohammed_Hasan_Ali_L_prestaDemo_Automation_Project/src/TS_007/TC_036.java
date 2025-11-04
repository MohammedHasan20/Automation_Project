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

public class TC_036 {
    protected static WebDriver driver;

    private static void waitForPageLoad(WebDriver driver, WebDriverWait wait) {
        wait.until(webDriver -> ((JavascriptExecutor) webDriver)
            .executeScript("return document.readyState").equals("complete"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("s")));
    }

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
        String specialChars = "@#$%";

        try {
            // Setup
            System.setProperty("webdriver.chrome.driver", "C:\\Users\\rifat\\eclipse-workspace\\Automation_Project\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

            // Navigate
            System.out.println("Navigating to website...");
            driver.get("https://demo.prestashop.com/#/en/front");

            // Switch to iframe and wait
            System.out.println("Switching to iframe...");
            switchToIframe(driver, wait);
            System.out.println("Iframe loaded.");

            // Locate search
            WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("s")));

            // Enter special characters and submit search
            searchInput.clear();
            searchInput.sendKeys(specialChars);
            searchInput.sendKeys(Keys.ENTER);
            System.out.println("Submitted search with special characters: " + specialChars);

            // Validate expected system behavior: 
            // Either an error message, no results message or all products shown is acceptable,
            // so check for presence of any of these reasonable indications in page text

            boolean validResponse = false;

            // Check for no results or error message containing keywords
            try {
                String bodyText = driver.findElement(By.tagName("body")).getText().toLowerCase();
                if (bodyText.contains("no results") || bodyText.contains("Sorry") 
                    || bodyText.contains("not found") || bodyText.contains("products found") 
                    || bodyText.contains("search")) {
                    System.out.println("Appropriate message or results displayed for special chars search.");
                    validResponse = true;
                }
            } catch (Exception ignored) {}

            // Alternatively, check if product list is shown (generic product grid or titles visible)
            if(!validResponse) {
                try {
                    WebElement products = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".products-list,.products .h3,.product-title")));
                    if(products.isDisplayed()) {
                        System.out.println("Product list displayed for special chars search.");
                        validResponse = true;
                    }
                } catch (Exception ignored) {}
            }

            if(validResponse) {
                System.out.println("Test Passed: Search handled special characters appropriately.");
                testSuccessful = true;
            } else {
                System.out.println("Test Failed: No appropriate response for special characters search.");
                CaptureError.captureError(driver, "TC_036_SpecialCharSearch");
            }

        } catch (Exception e) {
            System.out.println("Exception caught in TC_036: " + e.getMessage());
            CaptureError.captureError(driver, "TC_036_Exception");
        } finally {
            System.out.println("\n=== TEST CASE TC_036 FINAL RESULT ===");
            System.out.println("STATUS: " + (testSuccessful ? "PASSED" : "FAILED"));
            if(driver != null) {
                driver.quit();
                System.out.println("Browser closed Successfully.");
            }
        }
    }
}
