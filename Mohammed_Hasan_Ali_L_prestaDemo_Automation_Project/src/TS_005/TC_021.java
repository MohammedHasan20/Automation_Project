package TS_005;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import ErrorShotsCapture.CaptureError;

public class TC_021 {

	protected static WebDriver driver;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			// Step 1 : Setup
			// Browser Configuration
			System.setProperty("webdriver.chrome.driver",
					"C:\\Users\\rifat\\eclipse-workspace\\Automation_Project\\Driver\\chromedriver.exe");

			// Browser Initialization
			driver = new ChromeDriver();

			// Change To Full screen
			driver.manage().window().maximize();

			// Implicit wait
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

			// Step 2 : Navigate to the URL
			System.out.println("Navigating to website...");
			driver.get("https://demo.prestashop.com/#/en/front");

			// Explicit wait for the iframe and its contents
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

			// Step 3 : Switch to the iframe
			System.out.println("Waiting for iframe to load...");
			WebElement iframe = wait
					.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//iframe[@id='framelive']")));

			// Switch to the iframe
			driver.switchTo().frame(iframe);
			System.out.println("Switched to iframe successfully");

			// Step 4: Verify store logo visibility
			System.out.println("Verifying 'my store' logo visibility in the header...");

			// Locator targeting the image element by its common class and ID anchor.
			// Based on the HTML provided: //div[@id='_desktop_logo']/h1/a/img
			By logoLocator = By.xpath("//div[@id='_desktop_logo']//img[@class='logo img-fluid']");

			// Wait for the logo image element to be visible
			WebElement storeLogo = wait.until(ExpectedConditions.visibilityOfElementLocated(logoLocator));

			boolean isLogoVisible = storeLogo.isDisplayed();
			String altText = storeLogo.getAttribute("alt");

			System.out.println("Logo Image is displayed: " + isLogoVisible);
			System.out.println("Logo Alt Text: " + altText);

			// Verify visibility (Primary check)
			if (isLogoVisible) {
				// Secondary check for the expected alt text (e.g., "Prestashop" or "my store")
				if (altText.toLowerCase().contains("prestashop") || altText.toLowerCase().contains("store")) {
					System.out.println("Test Passed : 'my store' logo is clearly visible in the header.");
				} else {
					System.out.println("Test Passed : Logo is visible but alt text is unexpected: " + altText);
				}
			} else {
				System.out.println("Test Failed : Store logo is NOT visible or could not be located.");
				// capture the screen shots if failed
				CaptureError.captureError(driver, "TC_021_LogoNotVisible");
			}
		} catch (Exception e) {
			// Catch block to handle exceptions and capture screenshots
			System.out.println("Exception caught in TC_021 : " + e.getMessage());
			// capture the screen shots for unexpected error
			CaptureError.captureError(driver, "TC_021_RuntimeError");

		} finally {
			// Finally block to ensure the browser is closed
			if (driver != null) {
				driver.quit();
				System.out.println("Browser closed Successfully");
			}
		}

	}

}
