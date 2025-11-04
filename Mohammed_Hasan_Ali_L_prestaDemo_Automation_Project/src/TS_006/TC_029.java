package TS_006;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

// Assuming CaptureError is available or replaced with a mock implementation for demonstration
import ErrorShotsCapture.CaptureError;

public class TC_029 {

    protected static WebDriver driver;

    public static void main(String[] args) {
        boolean testSuccessful = false;

        try {
            // Setup: Browser configuration
            System.setProperty("webdriver.chrome.driver", "C:\\Users\\rifat\\eclipse-workspace\\Automation_Project\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            // Step 1: Navigate
            System.out.println("Navigating to website...");
            driver.get("https://demo.prestashop.com/#/en/front");
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

            // Step 2: Wait for iframe and switch
            System.out.println("Waiting for iframe to load...");
            WebElement iframe = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.xpath("//iframe[@id='framelive']"))
            );
            driver.switchTo().frame(iframe);
            System.out.println("Switched to iframe successfully");

            // Wait for the PrestaShop home page inside iframe to fully load
            System.out.println("Waiting for the PrestaShop home page main content to load...");
            WebElement searchBar = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("s"))
            );
            System.out.println("PrestaShop page loaded. Proceeding with language selector steps...");

            // Step 3: Click dropdown (no need to check 'English' is the selected/current language, just need it listed in the dropdown)
            System.out.println("Clicking on language selector dropdown...");
            WebElement languageDropdownButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[@data-toggle='dropdown' and contains(@class, 'btn-unstyle')]")
                )
            );
            languageDropdownButton.click();
            System.out.println("Language selector clicked successfully");

            // Step 4: Wait for options and list them
            System.out.println("Waiting for language options to appear in dropdown...");
            List<WebElement> languageOptions = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(
                    By.xpath("//ul[contains(@class, 'dropdown-menu')]//a")
                )
            );
            System.out.println("Number of language options found: " + languageOptions.size());

            if (languageOptions.size() > 0) {
                System.out.println("Test Step Passed: Language dropdown menu is visible and contains options.");
            } else {
                System.err.println("Test Step Failed: No language options found in dropdown.");
                CaptureError.captureError(driver, "TC_029_NoLanguageOptions");
                return;
            }

            // Step 5: Check if 'English' is listed (this is now the main pass criteria)
            boolean hasEnglish = false;
            System.out.println("Available language options:");
            for (WebElement languageOption : languageOptions) {
                String languageText = languageOption.getText().trim();
                if (!languageText.isEmpty()) {
                    System.out.println(" - " + languageText);
                }
                if (languageText.equalsIgnoreCase("English")) hasEnglish = true;
            }

            if (hasEnglish) {
                System.out.println("Test Step Passed: 'English' is present in the language dropdown options.");
            } else {
                System.err.println("Test Step Failed: 'English' not found in the language dropdown options.");
                CaptureError.captureError(driver, "TC_029_MissingEnglish");
                return;
            }

            // Step 6: Close the dropdown by clicking outside
            System.out.println("Closing language dropdown by clicking on the search bar...");
            searchBar.click();
            Thread.sleep(1000); // Let the UI update

            try {
                if (wait.until(ExpectedConditions.invisibilityOfAllElements(languageOptions))) {
                    System.out.println("Test Step Passed: Language dropdown closed successfully.");
                }
            } catch (Exception e) {
                System.err.println("Test Step Failed: Language dropdown did not close.");
                CaptureError.captureError(driver, "TC_029_DropdownNotClosed");
                return;
            }

            testSuccessful = true;

        } catch (Exception e) {
            System.err.println("--- FATAL EXCEPTION CAUGHT IN TC_029 ---");
            System.err.println("Exception: " + e.getMessage());
            e.printStackTrace();
            CaptureError.captureError(driver, "TC_029_FATAL");

        } finally {
            System.out.println("\n=== TEST CASE TC_029 FINAL RESULT ===");
            if (testSuccessful) {
                System.out.println("STATUS: PASSED - 'English' language option is listed and dropdown behavior is verified.");
            } else {
                System.err.println("STATUS: FAILED - Review console for error details.");
            }

            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed Successfully");
            }
        }
    }
}
