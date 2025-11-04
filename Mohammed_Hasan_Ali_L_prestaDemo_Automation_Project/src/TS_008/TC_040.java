package TS_008;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

// The CaptureError class must be defined or imported in your actual project setup.

public class TC_040 {
    protected static WebDriver driver;

    // --- Mock CaptureError Class (Replace with your actual implementation) ---
    private static class CaptureError {
        public static void captureError(WebDriver driver, String testCaseName) {
            System.err.println("Error captured for: " + testCaseName);
            // In a real project, this would capture a screenshot
        }
    }
    // ------------------------------------------------------------------------

    /**
     * Waits until the browser's document state is 'complete' and a specific element
     * (the search bar) is visible within the active frame.
     */
    private static void waitForPageLoad(WebDriver driver, WebDriverWait wait) {
        // Wait for document readiness
        wait.until(webDriver -> ((JavascriptExecutor)webDriver)
            .executeScript("return document.readyState").equals("complete"));
        
        // Wait for a known element (like the search bar) inside the iframe to be visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("s")));
    }

    /**
     * Switches to the default content, finds the main application iframe ('framelive'),
     * switches into it, and waits for its content to load.
     */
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
        final String TEST_CASE_NAME = "TC_040_AccessoriesCategoryNavigation";

        try {
            // Set up WebDriver
            System.setProperty("webdriver.chrome.driver", "C:\\Users\\rifat\\eclipse-workspace\\Automation_Project\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

            // Step 1 & 2: Navigate and switch to iframe
            System.out.println("Step 1: Navigating to site and switching to iframe...");
            driver.get("https://demo.prestashop.com/#/en/front");
            switchToIframe(driver, wait);

            // Step 3: Click ACCESSORIES category
            // We use XPath by text, as it is robust for navigation links
            System.out.println("Step 2: Clicking the 'Accessories' category link...");
            WebElement accessoriesCategory = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(text(), 'Accessories')]")
            ));
            String linkText = accessoriesCategory.getText().trim();
            System.out.println("Found category: " + linkText + ", clicking...");
            accessoriesCategory.click();

            // The click action reloads content inside the iframe, so we must re-switch context.
            System.out.println("Context lost due to navigation. Re-switching to iframe...");
            switchToIframe(driver, wait);


            // Step 4: Verify accessories products display (Expected Result)
            System.out.println("Step 3: Verifying successful navigation and content load...");
            boolean resultDisplayed = false;

            // Attempt 1: Look for subcategories or category-specific menu elements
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
                        System.out.println("Verification 2 Passed: Product listing displayed under Accessories.");
                        resultDisplayed = true;
                    }
                } catch (Exception ignored) {}
            }

            if (resultDisplayed) {
                System.out.println("Test Passed: ACCESSORIES category navigation showed expected content.");
                testSuccessful = true;
            } else {
                System.out.println("Test Failed: ACCESSORIES category navigation did not show subcategories or product listing.");
                CaptureError.captureError(driver, TEST_CASE_NAME);
            }
        } catch (Exception e) {
            System.err.println("--- FATAL EXCEPTION CAUGHT IN TC_040 ---");
            System.err.println("Exception: " + e.getMessage());
            e.printStackTrace();
            CaptureError.captureError(driver, TEST_CASE_NAME + "_Exception");
        } finally {
            System.out.println("\n=== TEST CASE TC_040 FINAL RESULT ===");
            System.out.println("STATUS: " + (testSuccessful ? "PASSED" : "FAILED"));
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed Successfully.");
            }
        }
    }
}