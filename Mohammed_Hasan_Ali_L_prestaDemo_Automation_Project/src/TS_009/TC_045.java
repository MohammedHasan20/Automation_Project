package TS_009;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ErrorShotsCapture.CaptureError;

public class TC_045 {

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

            // Step 4: Click on “Contact us” link
            Thread.sleep(3000); // small delay for iframe content to load
            WebElement contactUsLink = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Contact us')]")));
            contactUsLink.click();
            System.out.println("Clicked on 'Contact us' link.");

            // Step 5: Verify Contact Us page loaded
            WebElement contactHeader = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//h1[contains(text(),'Contact us')]")));
            if (contactHeader.isDisplayed()) {
                System.out.println("Contact Us page is displayed.");
            }

            // Step 6: Verify contact form or contact details visibility
            boolean formVisible = false;

            try {
                WebElement contactForm = wait.until(
                        ExpectedConditions.visibilityOfElementLocated(By.id("contact-form")));
                formVisible = contactForm.isDisplayed();
            } catch (Exception e) {
                System.out.println("Contact form not found, checking for contact information...");
                WebElement contactInfo = wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//section[contains(@class,'contact-rich')]")));
                formVisible = contactInfo.isDisplayed();
            }

            // Step 7: Final verification
            if (formVisible) {
                System.out.println("✅ Test Passed: Contact page displays contact form or contact information.");
            } else {
                System.out.println("❌ Test Failed: Contact page does not display any form or details.");
                CaptureError.captureError(driver, "TC_045");
            }

        } catch (Exception e) {
            System.out.println("Exception caught in TC_045: " + e.getMessage());
            CaptureError.captureError(driver, "TC_045");
        } finally {
            // Step 8: Close browser
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed successfully.");
            }
        }
    }
}
