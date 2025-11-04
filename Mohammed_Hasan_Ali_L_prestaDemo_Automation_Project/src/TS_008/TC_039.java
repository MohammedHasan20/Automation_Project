package TS_008;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import ErrorShotsCapture.CaptureError;

public class TC_039 {
    protected static WebDriver driver;

    private static void waitForPageLoad(WebDriver driver, WebDriverWait wait) {
        wait.until(webDriver -> ((JavascriptExecutor)webDriver)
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
        try {
            System.setProperty("webdriver.chrome.driver", "C:\\Users\\rifat\\eclipse-workspace\\Automation_Project\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

            // 1. Open the site, switch to iframe, wait for load
            driver.get("https://demo.prestashop.com/#/en/front");
            switchToIframe(driver, wait);

            // 2. Click ACCESSORIES category using robust XPath
            WebElement accessoriesCategory = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[@class='dropdown-item' and contains(text(), 'Accessories')]")
            ));
            String linkText = accessoriesCategory.getText().trim();
            System.out.println("Found category: " + linkText + ", clicking...");
            accessoriesCategory.click();

            // 3. Wait for product listing/grid to be displayed with "accessories" products
            boolean resultDisplayed = false;
            try {
                WebElement productGrid = wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".products-grid, .products-list, .product-title, .products .h3")));
                if(productGrid.isDisplayed()) {
                    // Optionally check some product name/texts to include "Accessories" or expected product pattern
                    String pageSource = driver.getPageSource().toLowerCase();
                    if(pageSource.contains("accessories") || pageSource.contains("watch") || pageSource.contains("bag")) {
                        System.out.println("Accessories products displayed.");
                        resultDisplayed = true;
                    }
                }
            } catch (Exception ignored) {}

            if (resultDisplayed) {
                System.out.println("Test Passed: ACCESSORIES category showed relevant products.");
                testSuccessful = true;
            } else {
                System.out.println("Test Failed: ACCESSORIES category did not display relevant products.");
                CaptureError.captureError(driver, "TC_039_AccessoriesCategory");
            }
        } catch (Exception e) {
            System.err.println("Exception in TC_039: " + e.getMessage());
            CaptureError.captureError(driver, "TC_039_Exception");
        } finally {
            System.out.println("\n=== TEST CASE TC_039 FINAL RESULT ===");
            System.out.println("STATUS: " + (testSuccessful ? "PASSED" : "FAILED"));
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed Successfully.");
            }
        }
    }
}
