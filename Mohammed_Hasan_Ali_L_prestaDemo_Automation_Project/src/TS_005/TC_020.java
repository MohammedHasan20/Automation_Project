package TS_005;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

// NOTE: You must have a working 'ErrorShotsCapture.CaptureError' class in your project.
import ErrorShotsCapture.CaptureError;

public class TC_020 {
    
    protected static WebDriver driver;
    
    public static void main(String[] args) {
        try {
            // Step 1: SetUp 
            System.setProperty("webdriver.chrome.driver", "C:\\Users\\rifat\\eclipse-workspace\\Automation_Project\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            
            // Step 2: Navigate to the url
            System.out.println("Navigate to the url ....");
            driver.get("https://demo.prestashop.com/#/en/front");
            
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
            
            // Step 3: Wait for and switch to the iframe
            System.out.println("Waiting for iframe to load");
            WebElement iframe = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.xpath("//iframe[@id='framelive']"))
            );
            driver.switchTo().frame(iframe);
            System.out.println("Switch to iframe successfully");
            
            // *** CORRECTION: REMOVED Thread.sleep(3000) for better synchronization ***
            
            // Step 4: Verify Cart icon with initial count 0
            System.out.println("Looking for cart icon...");
            
            // *** CORRECTION: Used a more reliable XPath for the cart count span ***
            WebElement cartElement = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@class='cart-products-count']"))
            );
            
            // Wait for the text to settle and contain the expected '0'
            wait.until(ExpectedConditions.textToBePresentInElement(cartElement, "0"));

            String cartText = cartElement.getText();
            System.out.println("Cart element text: " + cartText);
            
            // The text might be "(0)" or "0"
            String cartCount = cartText.replaceAll("[^0-9]", "");
            System.out.println("Extracted cart count: " + cartCount);
            
            boolean isCartVisible = cartElement.isDisplayed();
            boolean isCorrectInitialCount = cartCount.equals("0");
            
            System.out.println("Is cart visible: " + isCartVisible);
            System.out.println("Has correct initial count (0): " + isCorrectInitialCount);
            
            if (isCartVisible && isCorrectInitialCount) {
                System.out.println("Test Passed : Cart icon shows '0' count successfully");
            } else {
                System.out.println("Test Failed : Cart icon does not show correct initial state or count");
                CaptureError.captureError(driver, "TC_020_Failure_Count_Mismatch");
            }
            
        } catch (Exception e) {
            System.out.println("Exception caught in TC_020: " + e.getMessage());
            CaptureError.captureError(driver, "TC_020_Runtime_Error");
        } finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed successfully");
            }
        }
    }
}