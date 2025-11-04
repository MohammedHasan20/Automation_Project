package ErrorShotsCapture;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class CaptureError {
	
	public static void captureError(WebDriver driver,String testName) {
		
		try {
			TakesScreenshot ts = (TakesScreenshot)driver; 
			File src = ts.getScreenshotAs(OutputType.FILE);
			String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
			File dest = new File("./errorshots/ "+testName +"_"+timestamp+" .png");
			FileHandler.copy(src, dest);
			System.out.println("Screenshot captured: "+dest.getAbsolutePath());
			
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("Unable to capture screenshot : "+ e.getMessage());
		}
		

	}

}
