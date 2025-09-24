package UsingAssertions;

import java.time.Duration;
import org.testng.asserts.SoftAssert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class UsingSoftAssert {
	
	@Test
	public void SoftAssert() {
		//Launch the browser
		WebDriver driver=new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//navigate to an application
		driver.get("https://www.flipkart.com/");
		
		//Using soft Assert
		SoftAssert s = new SoftAssert();
		s.assertNotEquals(driver.getCurrentUrl(), "facebook");
		s.assertNull(s);
		s.assertFalse(driver.getCurrentUrl().contains("flipkart"));
		
		//close the browser
		driver.quit();
		
		
	}

}
