package TS_009;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ErrorShotsCapture.CaptureError;

public class TC_049 {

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
            Actions actions = new Actions(driver);

            // Step 2: Navigate to application URL
            System.out.println("Navigating to website...");
            driver.get("https://demo.prestashop.com/#/en/front");

            // Wait for iframe and switch to it
            WebElement iframe = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("framelive")));
            driver.switchTo().frame(iframe);
            System.out.println("Switched to iframe");

            // Step 3: Find Contact us link and get initial style
            WebElement contactUsLink = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Contact us')]")));
            
            // Get initial CSS properties
            String initialColor = contactUsLink.getCssValue("color");
            String initialTextDecoration = contactUsLink.getCssValue("text-decoration");
            System.out.println("Initial color: " + initialColor);
            System.out.println("Initial text decoration: " + initialTextDecoration);

            // Step 4: Hover mouse over Contact us link
            System.out.println("Hovering over Contact us link...");
            actions.moveToElement(contactUsLink).perform();
            Thread.sleep(2000); // Wait for hover effect

            // Step 5: Get CSS properties after hover
            String hoverColor = contactUsLink.getCssValue("color");
            String hoverTextDecoration = contactUsLink.getCssValue("text-decoration");
            System.out.println("Hover color: " + hoverColor);
            System.out.println("Hover text decoration: " + hoverTextDecoration);

            // Step 6: Verify visual feedback
            boolean visualChangeDetected = false;

            // Check for color change
            if (!initialColor.equals(hoverColor)) {
                visualChangeDetected = true;
                System.out.println("✅ Color changed from " + initialColor + " to " + hoverColor);
            }

            // Check for text decoration change (underline)
            if (!initialTextDecoration.equals(hoverTextDecoration)) {
                visualChangeDetected = true;
                System.out.println("Text decoration changed from " + initialTextDecoration + " to " + hoverTextDecoration);
            }

            // Check for background color change
            String initialBackground = contactUsLink.getCssValue("background-color");
            String hoverBackground = contactUsLink.getCssValue("background-color");
            if (!initialBackground.equals(hoverBackground)) {
                visualChangeDetected = true;
                System.out.println("Background color changed");
            }

            // Final verification
            if (visualChangeDetected) {
                System.out.println("Test Passed: Contact us link showed visual change on hover.");
            } else {
                System.out.println("Test Failed: No visual change detected on hover.");
                System.out.println("Initial: Color=" + initialColor + ", Decoration=" + initialTextDecoration);
                System.out.println("After Hover: Color=" + hoverColor + ", Decoration=" + hoverTextDecoration);
                CaptureError.captureError(driver, "TC_049");
            }

        } catch (Exception e) {
            System.out.println("Exception caught in TC_049: " + e.getMessage());
            e.printStackTrace();
            CaptureError.captureError(driver, "TC_049");
        } finally {
            // Close browser
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed successfully.");
            }
        }
    }
}