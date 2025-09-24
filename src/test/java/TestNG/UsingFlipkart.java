package TestNG;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import BaseClassUtility.BaseClass;

public class UsingFlipkart extends BaseClass {
	@Parameters("browser")

	@Test(groups="smoke")
	public void Flipkart(String BROWSER) throws InterruptedException {
		 WebDriver driver=null;
		//launch the browser    
		 if(BROWSER.equals("chrome")) {
			 driver = new ChromeDriver();
		 }
		 else if(BROWSER.equals("edge")) {
			 driver = new EdgeDriver();
		 }
		 else if(BROWSER.equals("firefox")) {
			 driver = new FirefoxDriver();
		 }
		 else {
			 driver = new ChromeDriver();
		 }		 
	 
	       //maximize the window in web page
			 driver.manage().window().maximize();
		   //implicit wait statement
			 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));	 
	       //navigate to an application
		 	 driver.get("https://www.flipkart.com");
			 Thread.sleep(3000);
			 
			 System.out.println("flipkart");
			 				
	       // close the browser
	        driver.quit();

	}

	

	}


