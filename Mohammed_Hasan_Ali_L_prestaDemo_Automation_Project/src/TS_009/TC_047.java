package TS_009;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ErrorShotsCapture.CaptureError;

public class TC_047 {

    protected static WebDriver driver;

    public static void main(String[] args) {
        try {
            // Step 1: Browser setup
            System.setProperty("webdriver.chrome.driver",
                    "C:\\Users\\rifat\\eclipse-workspace\\Automation_Project\\Driver\\chromedriver.exe");

            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            // Step 2: Navigate to application URL
            System.out.println("Navigating to website...");
            driver.get("https://demo.prestashop.com/#/en/front");

            // Step 3: Wait for iframe to load and switch to it
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
            System.out.println("Waiting for iframe to load...");
            WebElement iframe = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("framelive")));
            driver.switchTo().frame(iframe);
            System.out.println("Switched to iframe successfully.");

            // Step 4: Navigate to contact page by clicking "Contact us" link
            Thread.sleep(3000); // small delay for iframe content to load
            WebElement contactUsLink = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Contact us')]")));
            contactUsLink.click();
            System.out.println("Clicked on 'Contact us' link - navigating to contact page.");

            // Step 5: Wait for page to load and verify browser tab title
            System.out.println("Waiting for contact page to load...");
            
            // Wait for the page title to contain contact-related text
            wait.until(ExpectedConditions.not(ExpectedConditions.titleIs("")));
            
            // Get the actual page title
            String actualTitle = driver.getTitle();
            System.out.println("Actual page title: " + actualTitle);

            // Step 6: Verify browser tab title contains "Contact Us" or similar
            boolean titleVerified = false;
            String expectedKeyword = "Contact";
            
            // Convert to lowercase for case-insensitive comparison
            String lowerCaseTitle = actualTitle.toLowerCase();
            
            // Check for various possible contact page title patterns
            if (lowerCaseTitle.contains("contact us")) {
                titleVerified = true;
            } else if (lowerCaseTitle.contains("contact")) {
                titleVerified = true;
            } else if (lowerCaseTitle.contains("customer service")) {
                titleVerified = true;
            } else if (lowerCaseTitle.contains("get in touch")) {
                titleVerified = true;
            } else if (lowerCaseTitle.contains("support")) {
                titleVerified = true;
            }
            
            // Additional check for exact match or partial match
            if (actualTitle.equals("Contact Us") || 
                actualTitle.equals("Contact us") || 
                actualTitle.contains("Contact")) {
                titleVerified = true;
            }

            // Step 7: Final verification
            if (titleVerified) {
                System.out.println("Test Passed: Browser tab shows appropriate contact page title.");
                System.out.println("Actual Title: " + actualTitle);
            } else {
                System.out.println("Test Failed: Browser tab does not show expected contact page title.");
                System.out.println("Expected: Title containing 'Contact Us' or similar");
                System.out.println("Actual: " + actualTitle);
                CaptureError.captureError(driver, "TC_047");
            }

        } catch (Exception e) {
            System.out.println("Exception caught in TC_047: " + e.getMessage());
            e.printStackTrace();
            CaptureError.captureError(driver, "TC_047");
        } finally {
            // Step 8: Close browser
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed successfully.");
            }
        }
    }
}