package TS_006;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import ErrorShotsCapture.CaptureError;

public class TC_030 {
    protected static WebDriver driver;

    // Utility to switch and wait for iframe and full page load
    private static void switchToIframe(WebDriver driver, WebDriverWait wait) {
        driver.switchTo().defaultContent();
        WebElement iframe = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//iframe[@id='framelive']")));
        driver.switchTo().frame(iframe);
        waitForPageLoad(driver, wait);
    }

    // Utility to ensure full load (document.readyState == 'complete') and key element visible
    private static void waitForPageLoad(WebDriver driver, WebDriverWait wait) {
        wait.until(webDriver -> ((JavascriptExecutor) webDriver)
            .executeScript("return document.readyState").equals("complete"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("s")));
    }

    public static void main(String[] args) {
        boolean testSuccessful = false;
        String currentLang = "";
        String newLanguage = "Español";
        try {
            // Step 1: Setup
            System.setProperty("webdriver.chrome.driver", "C:\\Users\\rifat\\eclipse-workspace\\Automation_Project\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

            // Step 2: Navigate
            System.out.println("Navigating to site...");
            driver.get("https://demo.prestashop.com/#/en/front");

            // Step 3: Switch to iframe and wait for ready
            System.out.println("Switching to iframe...");
            switchToIframe(driver, wait);
            System.out.println("Switched to iframe and page loaded.");

            // Step 4: Click language selector (current language button)
            WebElement languageButton = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-toggle='dropdown']"))
            );
            currentLang = languageButton.getText().trim();
            System.out.println("Current Language: " + currentLang);

            languageButton.click();
            System.out.println("Clicked language selector.");

            // Step 5: Select a different language (Español)
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//ul[contains(@class,'dropdown-menu')]"))
            );
            String languageXpath = String.format("//ul[contains(@class,'dropdown-menu')]//a[contains(text(), '%s')]", newLanguage);
            WebElement spanishOption = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(languageXpath))
            );
            spanishOption.click();
            System.out.println("Clicked Español option.");

            // Step 6: Wait for reload and re-establish iframe
            wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/en/")));
            switchToIframe(driver, wait);
            System.out.println("Page reloaded and iframe context re-established.");

            // Step 7: Verify language actually changed
            WebElement updatedLanguageButton = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@data-toggle='dropdown']"))
            );
            String updatedLang = updatedLanguageButton.getText().trim();
            System.out.println("New Language: " + updatedLang);

            if (!updatedLang.equals(currentLang) && updatedLang.contains(newLanguage)) {
                System.out.println("Test Passed: Language changed to '" + updatedLang + "'");
                testSuccessful = true;
            } else {
                System.out.println("Test Failed: Language did not change as expected.");
                CaptureError.captureError(driver, "TC_030_LanguageChange");
            }
        } catch (Exception e) {
            System.out.println("Exception caught in TC_030: " + e.getMessage());
            CaptureError.captureError(driver, "TC_030_Exception");
        } finally {
            System.out.println("\n=== TEST CASE TC_030 FINAL RESULT ===");
            System.out.println("STATUS: " + (testSuccessful ? "PASSED" : "FAILED"));
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed Successfully.");
            }
        }
    }
}
