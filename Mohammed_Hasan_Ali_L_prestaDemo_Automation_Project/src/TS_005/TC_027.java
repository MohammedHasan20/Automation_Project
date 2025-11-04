package TS_005;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import ErrorShotsCapture.CaptureError;

public class TC_027 {
    
    protected static WebDriver driver;

    public static void main(String[] args) {
        try {
            // Step 1: Setup 
            // Browser Configuration
            System.setProperty("webdriver.chrome.driver", "C:\\Users\\rifat\\eclipse-workspace\\Automation_Project\\Driver\\chromedriver.exe");
            
            // Browser Initialization
            driver = new ChromeDriver();
            
            // Change To Full screen 
            driver.manage().window().maximize();
            
            // Implicit wait 
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            
            // Step 2: Navigate to the URL Or website
            System.out.println("Navigating to website...");
            driver.get("https://demo.prestashop.com/#/en/front");
            
            // Explicit wait for the iframe to appear
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
            
            // Step 3: Switch to iframe
            System.out.println("Waiting for iframe to load...");
            WebElement iframe = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.xpath("//iframe[@id='framelive']"))
            );
            
            // Switch to the iframe
            driver.switchTo().frame(iframe);
            System.out.println("Switched to iframe successfully");
            
            // Wait for content inside iframe to load
            Thread.sleep(3000);
            
            // Step 4: Scroll to Popular Products section using h2 tag
            System.out.println("Scrolling to Popular Products section...");
            
            // Find Popular Products section using h2 tag
            WebElement popularProductsTitle = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//h2[contains(@class, 'products-section-title') and contains(text(), 'Popular Products')]")
                )
            );
            
            // Scroll to the Popular Products section using JavaScript
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", popularProductsTitle);
            System.out.println("Scrolled to Popular Products section successfully");
            
            Thread.sleep(2000);
            
            // Step 5: Find the featured products section
            WebElement featuredProductsSection = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//section[contains(@class, 'featured-products')]")
                )
            );
            
            // Step 6: Hover over the first product in Popular Products
            System.out.println("Looking for products in Popular Products section...");
            
            // Wait for products to be visible within the featured products section
            WebElement firstProduct = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//section[contains(@class, 'featured-products')]//article[1]")
                )
            );
            
            // Hover over the first product using Actions class
            Actions actions = new Actions(driver);
            System.out.println("Hovering over the first product...");
            actions.moveToElement(firstProduct).perform();
            Thread.sleep(2000);
            
            // Step 7: Click Quick View button
            System.out.println("Clicking Quick View button...");
            WebElement quickViewBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.xpath("//section[contains(@class, 'featured-products')]//article[1]//a[contains(@class, 'quick-view')]")
                )
            );
            quickViewBtn.click();
            System.out.println("Quick View button clicked successfully");
            
            // Step 8: Wait for modal to open
            System.out.println("Waiting for Quick View modal to open...");
            WebElement quickViewModal = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[contains(@class, 'modal-dialog') and contains(@class, 'quickview')]")
                )
            );
            
            // Step 9: Get initial cart count
            WebElement cartCountElement = driver.findElement(
                By.xpath("//span[@class='cart-products-count']")
            );
            String initialCartCount = cartCountElement.getText().replaceAll("[^0-9]", "");
            System.out.println("Initial cart count: " + initialCartCount);
            
            // Step 10: Scroll to quantity section first
            System.out.println("Scrolling to quantity section...");
            WebElement quantitySection = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//div[contains(@class, 'product-quantity')]")
                )
            );
            
            // Scroll to quantity section using JavaScript
            js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", quantitySection);
            System.out.println("Scrolled to quantity section successfully");
            Thread.sleep(1000);
            
            // Step 11: Scroll to add-to-cart button
            System.out.println("Scrolling to Add to Cart button...");
            WebElement addToCartBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(@class, 'btn-primary') and contains(@class, 'add-to-cart')]")
                )
            );
            
            // Scroll to the Add to Cart button using JavaScript
            js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", addToCartBtn);
            System.out.println("Scrolled to Add to Cart button successfully");
            Thread.sleep(1000);
            
            // Step 12: Click Add to Cart button
            System.out.println("Clicking Add to Cart button...");
            addToCartBtn.click();
            System.out.println("Add to Cart button clicked successfully");
            
            // Step 13: Wait for cart to update and verify count increased
            System.out.println("Waiting for cart count to update...");
            
            // Wait for the cart count to change
            wait.until(ExpectedConditions.not(
                ExpectedConditions.textToBe(
                    By.xpath("//span[@class='cart-products-count']"), 
                    "(" + initialCartCount + ")"
                )
            ));
            
            // Get updated cart count
            String updatedCartCount = cartCountElement.getText().replaceAll("[^0-9]", "");
            System.out.println("Updated cart count: " + updatedCartCount);
            
            // Step 14: Verify cart count increased
            int initialCount = Integer.parseInt(initialCartCount);
            int updatedCount = Integer.parseInt(updatedCartCount);
            
            if (updatedCount == initialCount + 1) {
                System.out.println("Test Passed : Cart count increased from " + initialCount + " to " + updatedCount);
            } else {
                System.out.println("Test Failed : Cart count did not increase properly. Expected: " + (initialCount + 1) + ", Actual: " + updatedCount);
                CaptureError.captureError(driver, "TC_027");
            }
            
            // Step 15: Close the modal
            System.out.println("Closing the modal...");
            WebElement closeModalBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.xpath("//div[contains(@class, 'modal-dialog')]//button[contains(@class, 'close')]")
                )
            );
            closeModalBtn.click();
            System.out.println("Modal closed successfully");
            
        } catch (Exception e) {
            System.out.println("Exception caught in TC_027 : " + e.getMessage());
            e.printStackTrace();
            // Capture screenshot for unexpected error
            CaptureError.captureError(driver, "TC_027");
            
        } finally {
            // Always close the browser, even if an exception occurs
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed Successfully");
            }
        }
    }
}