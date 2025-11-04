package TS_005;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import ErrorShotsCapture.CaptureError;

public class TC_019 {
    
    protected static WebDriver driver;

    public static void main(String[] args) {
        
        try {
            // Step 1: Setup 
            // Browser Configuration
            System.setProperty("webdriver.chrome.driver", "C:\\Users\\rifat\\eclipse-workspace\\Automation_Project\\Driver\\chromedriver.exe");
            
            // Browser Initialization
            driver = new ChromeDriver();
            
            // Change to full screen
            driver.manage().window().maximize();
            
            // Implicit timeout 
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            
            // Step 2: Navigate to the URL or website
            System.out.println("Navigate to website....");
            driver.get("https://demo.prestashop.com/#/en/front");
            
            // Explicit wait 
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
            
            // Step 3: Wait for and switch to iframe
            System.out.println("Waiting for iframe to load...");
            WebElement iframe = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.xpath("//iframe[@id='framelive']"))
            );
            
            // Switch to iframe 
            driver.switchTo().frame(iframe);
            System.out.println("Switched to iframe successfully");
            
            // Wait a bit more for the content inside iframe to load
            Thread.sleep(3000);
            
            System.out.println("Looking for the Sign-in Link....");
            
            // Wait for the Sign-in link to be present - with alternative locators
            WebElement signInLink = null;
            try {
                // Try the first locator
                signInLink = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.xpath("//span[contains(text(), 'Sign in')]"))
                );
            } catch (Exception e) {
                // If first locator fails, try alternative
                System.out.println("First locator failed, trying alternative...");
                signInLink = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.xpath("//a[contains(@title, 'Sign in')]"))
                );
            }
            
            // Check if Sign-in link is visible
            boolean isSignInVisible = signInLink.isDisplayed();
            System.out.println("Is Sign-in link visible: " + isSignInVisible);
            
            // Check if Sign-in link is enabled/clickable
            boolean isSignInClickable = signInLink.isEnabled();
            System.out.println("Is Sign-in link clickable: " + isSignInClickable);
            
            // Get the text of Sign-in link
            String signInText = signInLink.getText();
            System.out.println("Sign-in link text: " + signInText);
            
            // Verification
            if (isSignInVisible && isSignInClickable && signInText.contains("Sign in")) {
                System.out.println("Test Passed : Sign-in link is visible and clickable");
                
                // Test click functionality with verification
                try {
                    System.out.println("Clicking Sign-in link...");
                    signInLink.click();
                    
                    // Wait for navigation and verify we're on login page
                    Thread.sleep(2000);
                    
                    // Verify we're on the authentication page
                    WebElement authHeader = wait.until(
                        ExpectedConditions.presenceOfElementLocated(By.xpath("//h1[contains(text(), 'Log in') or contains(text(), 'Authentication')]"))
                    );
                    
                    if (authHeader.isDisplayed()) {
                        System.out.println("Successfully navigated to login page after clicking Sign-in");
                    } else {
                        System.out.println("Could not verify navigation to login page");
                    }
                    
                } catch (Exception clickEx) {
                    System.out.println("Sign-in link click test failed: " + clickEx.getMessage());
                    CaptureError.captureError(driver, "TC_019_Click_Error");
                }
                
            } else {
                System.out.println("Test Failed : Sign-in link is not properly visible or clickable");
                System.out.println("Visible: " + isSignInVisible + ", Clickable: " + isSignInClickable + ", Text: " + signInText);
                // Capture screenshot if failed
                CaptureError.captureError(driver, "TC_019");
            }
            
        } catch (Exception e) {
            System.out.println("Exception caught in TC_019: " + e.getMessage());
            e.printStackTrace(); // This will show more detailed error information
            // Capture screenshot for unexpected error
            CaptureError.captureError(driver, "TC_019");
        } finally {
            // Always close the browser, even if an exception occurs
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed successfully");
            }
        }
    }
}