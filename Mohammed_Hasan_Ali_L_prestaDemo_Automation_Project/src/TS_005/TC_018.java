package TS_005;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import ErrorShotsCapture.CaptureError;

public class TC_018 {
	
	protected static WebDriver driver;


	public static void main(String[] args) {
		try {
			// Step 1 : Setup 
			//Browser Configuration
			System.setProperty("webdriver.chrome.driver", "C:\\Users\\rifat\\eclipse-workspace\\Automation_Project\\Driver\\chromedriver.exe");
			
			
			// Browser Initialization
			driver=new ChromeDriver();
			
			
			// Change To Full screen 
			driver.manage().window().maximize();
			
			
			
			//implicit wait 
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			
			
			// Step 2 : Navigate to the URL Or website
			System.out.println("Navigating to website...");
			driver.get("https://demo.prestashop.com/#/en/front");
			
			//  Explicit wait for the language selector to appear
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
			
			
			// Step 3 : Verify Languages Selector
            
            System.out.println("Waiting for iframe to load...");
            WebElement iframe = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.xpath("//iframe[@id='framelive']"))
            );
            
            // Switch to the iframe
            driver.switchTo().frame(iframe);
            System.out.println("Switched to iframe successfully");
            
            // Wait a bit more for the content inside iframe to load
            Thread.sleep(3000);
			
            WebElement languageDropDown = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@class=\"expand-more\"]"))
            );
			String VerifyLang = languageDropDown.getText();
			System.out.println(VerifyLang);
			
			if (VerifyLang.contains("English")) {
				System.out.println("Test Passed : Language Selector display 'English'");
			}
			else {
				System.out.println("Test Failed : 'English' not displayed");
				// capture the screen shots if failed
				CaptureError.captureError(driver, "TC_018");
			}
		} catch (Exception e) {
			System.out.println("Exception caught in TC_018 : "+ e.getMessage());
			// capture the screen shots  unexpected error
			CaptureError.captureError(driver, "TC_018");
		
		}finally {
			// always close the browser, even if an exception occur
			if(driver != null) {
				driver.quit();
				System.out.println("Browser closed Successfully");
			}
		}
		
	}

}
