package TS_008;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

// Assuming CaptureError is available or replaced with a mock implementation for demonstration
// import ErrorShotsCapture.CaptureError;

public class TC_038 {
    protected static WebDriver driver;

    // --- Mock CaptureError Class (Replace with your actual implementation) ---
    private static class CaptureError {
        public static void captureError(WebDriver driver, String testCaseName) {
            System.err.println("Error captured for: " + testCaseName);
            // In a real project, this would capture a screenshot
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
        final String TEST_CASE_NAME = "TC_038_ClothesCategoryNavigation";

        try {
            System.setProperty("webdriver.chrome.driver", "C:\\Users\\rifat\\eclipse-workspace\\Automation_Project\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

            // 1. Open the site, switch to iframe, wait for load
            System.out.println("Step 1: Navigating to site and switching to iframe...");
            driver.get("https://demo.prestashop.com/#/en/front");
            switchToIframe(driver, wait);

            // 2. Click CLOTHES category using robust XPath
            System.out.println("Step 2: Clicking the 'Clothes' category link...");
            WebElement clothesCategory = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[@class='dropdown-item' and contains(text(), 'Clothes')]")
            ));
            String linkText = clothesCategory.getText().trim();
            System.out.println("Found category: " + linkText + ", clicking...");
            clothesCategory.click();

            // The page will likely reload inside the iframe. Need to re-switch context.
            System.out.println("Context lost due to navigation. Re-switching to iframe...");
            switchToIframe(driver, wait);


            // 3. Wait for either subcategories or a product page/listing to be displayed
            System.out.println("Step 3: Verifying successful navigation to category page...");
            boolean resultDisplayed = false;

            // Attempt 1: Look for subcategories or category-specific menu
            try {
                WebElement subcatSection = wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".subcategory-image, .category-sub-menu, .categories, .subcategory-list")));
                if (subcatSection.isDisplayed()) {
                    System.out.println("Verification 1 Passed: Subcategories or category menu displayed.");
                    resultDisplayed = true;
                }
            } catch (Exception ignored) {}

            // Attempt 2: If no subcategories, look for a product listing grid/titles
            if (!resultDisplayed) {
                try {
                    // Check for common product listing elements
                    WebElement productListing = wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".products-grid, .products-list, .product-title, .products .h3")));
                    if (productListing.isDisplayed()) {
                        System.out.println("Verification 2 Passed: Product listing displayed under Clothes.");
                        resultDisplayed = true;
                    }
                } catch (Exception ignored) {}
            }

            if (resultDisplayed) {
                System.out.println("Test Passed: CLOTHES category navigation showed expected content.");
                testSuccessful = true;
            } else {
                System.out.println("Test Failed: CLOTHES category navigation did not show subcategories or product listing.");
                CaptureError.captureError(driver, TEST_CASE_NAME);
            }
        } catch (Exception e) {
            System.err.println("--- FATAL EXCEPTION CAUGHT IN TC_038 ---");
            System.err.println("Exception: " + e.getMessage());
            e.printStackTrace();
            CaptureError.captureError(driver, TEST_CASE_NAME + "_Exception");
        } finally {
            System.out.println("\n=== TEST CASE TC_038 FINAL RESULT ===");
            System.out.println("STATUS: " + (testSuccessful ? "PASSED" : "FAILED"));
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed Successfully.");
            }
        }
    }
}