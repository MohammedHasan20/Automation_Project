package TS_009;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ErrorShotsCapture.CaptureError;

public class TC_051 {

    protected static WebDriver driver;

    public static void main(String[] args) {
        try {
            // Step 1: Browser setup
            System.setProperty("webdriver.chrome.driver",
                    "C:\\Users\\rifat\\eclipse-workspace\\Automation_Project\\Driver\\chromedriver.exe");

            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

            // Step 2: Navigate to application URL
            System.out.println("Navigating to website...");
            driver.get("https://demo.prestashop.com/#/en/front");

            // Wait for iframe and switch to it
            WebElement iframe = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("framelive")));
            driver.switchTo().frame(iframe);
            System.out.println("Switched to iframe");

            // Step 3: Check header layout - get Contact us link position
            WebElement contactUsLink = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//a[contains(text(),'Contact us')]")));
            
            Rectangle contactRect = contactUsLink.getRect();
            System.out.println("Contact us link position - X: " + contactRect.getX() + ", Y: " + contactRect.getY() + 
                             ", Width: " + contactRect.getWidth() + ", Height: " + contactRect.getHeight());

            // Step 4: Get other header elements
            WebElement[] headerElements = {
                driver.findElement(By.cssSelector(".logo")),
                driver.findElement(By.cssSelector(".search-widget, [type='search']")),
                driver.findElement(By.cssSelector(".user-info, .account")),
                driver.findElement(By.cssSelector(".cart, .shopping-cart")),
                driver.findElement(By.xpath("//a[contains(text(),'Sign in')]")),
                driver.findElement(By.xpath("//a[contains(text(),'Home')]"))
            };

            String[] elementNames = {"Logo", "Search", "User Info", "Cart", "Sign in", "Home"};

            boolean noOverlap = true;

            // Check overlap with each header element
            for (int i = 0; i < headerElements.length; i++) {
                try {
                    if (headerElements[i].isDisplayed()) {
                        Rectangle elementRect = headerElements[i].getRect();
                        System.out.println(elementNames[i] + " position - X: " + elementRect.getX() + ", Y: " + elementRect.getY() + 
                                         ", Width: " + elementRect.getWidth() + ", Height: " + elementRect.getHeight());

                        // Check for overlap
                        boolean overlaps = checkOverlap(contactRect, elementRect);
                        
                        if (overlaps) {
                            System.out.println("❌ Overlap detected with: " + elementNames[i]);
                            noOverlap = false;
                        } else {
                            System.out.println("✅ No overlap with: " + elementNames[i]);
                        }
                    }
                } catch (Exception e) {
                    System.out.println("Element not found: " + elementNames[i]);
                }
            }

            // Step 5: Final verification
            if (noOverlap) {
                System.out.println("✅ Test Passed: Contact us does not overlap with other header elements.");
            } else {
                System.out.println("❌ Test Failed: Contact us overlaps with other header elements.");
                CaptureError.captureError(driver, "TC_051");
            }

        } catch (Exception e) {
            System.out.println("Exception caught in TC_051: " + e.getMessage());
            e.printStackTrace();
            CaptureError.captureError(driver, "TC_051");
        } finally {
            // Close browser
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed successfully.");
            }
        }
    }

    // Method to check if two elements overlap
    private static boolean checkOverlap(Rectangle rect1, Rectangle rect2) {
        return rect1.getX() < rect2.getX() + rect2.getWidth() &&
               rect1.getX() + rect1.getWidth() > rect2.getX() &&
               rect1.getY() < rect2.getY() + rect2.getHeight() &&
               rect1.getY() + rect1.getHeight() > rect2.getY();
    }
}