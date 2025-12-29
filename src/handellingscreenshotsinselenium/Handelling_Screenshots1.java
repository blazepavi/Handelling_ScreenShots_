package handellingscreenshotsinselenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import reusabilityscnreenshots.Reusabilty_Scnreenshots;
import utility.helper;

public class Handelling_Screenshots1 {
	public WebDriver driver;
	
	@Test
	public void Browser() throws Exception
	{
		 driver = helper.startBrowser("Chrome");
         driver.navigate().to("https://practicetestautomation.com/practice-test-login/");
         Thread.sleep(5000);
         Reusabilty_Scnreenshots.capturedscreenshots(driver, "A. Launch Application - TakeScreenShot");
         
         driver.manage().window().maximize();
     	 driver.findElement(By.id("username")).sendKeys("student");
     	 driver.findElement(By.name("password")).sendKeys("Password123");
     	 //Thread.sleep(5000);
     	 //driver.findElement(By.xpath("/html/body/div/div/section/section/div[1]/button"));
     	 driver.findElement(By.xpath("//button[@id='submit']")).click();
         
         
         Reusabilty_Scnreenshots.capturedscreenshots(driver, "B.Click Sign In Button - TakeScreenShot");
         driver.quit();         
         
         
        
	}

}
