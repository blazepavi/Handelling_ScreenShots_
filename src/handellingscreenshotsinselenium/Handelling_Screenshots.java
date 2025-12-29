package handellingscreenshotsinselenium;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import utility.helper;

public class Handelling_Screenshots {
	public WebDriver driver;
	@Test
	public void Screenshots() throws IOException {
		 driver = helper.startBrowser("chrome");
	     driver.navigate().to("https://the-internet.herokuapp.com/javascript_alerts");
	     
	     
	     TakesScreenshot ts = (TakesScreenshot) driver;
	     File source = ts.getScreenshotAs(OutputType.FILE);
	     FileUtils.copyFile(source, new File("./ScreenShots/Javascript HomePage.png"));
	     System.out.println("Captured Screenshots");
	     driver.quit();
	     
	     
	     
	     
		
	}
}
