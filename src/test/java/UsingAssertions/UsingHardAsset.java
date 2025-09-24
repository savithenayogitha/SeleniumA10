package UsingAssertions;

import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UsingHardAsset {
	
	@Test
	public void HardAssert() {
		
		//Launch the browser
		WebDriver driver=new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//navigate to an application
		driver.get("https://www.flipkart.com/");
		
		//Validate the webpage
		//if(driver.getTitle().contains("Online Shopping Site for Mobiles, Electronics, Furniture")) {
		//System.out.println("Test Pass");
		//}
		//else {
		//	System.out.println("Test Fail");
		//}
		//Using Hard Assert
		//Assert.assertEquals(driver.getTitle(),"Online Shopping Site for Mobiles, Electronics, Furniture");
		Assert.assertNotNull(driver);
		Assert.assertTrue(driver.getCurrentUrl().contains("flipkart"));
		
		//fail the testscript
		Assert.fail();
		//close the browser
		driver.quit();
	}

}
