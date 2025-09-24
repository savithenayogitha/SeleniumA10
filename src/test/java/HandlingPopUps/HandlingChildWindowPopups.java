package HandlingPopUps;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingChildWindowPopups {
	
	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		  WebDriver driver = new ChromeDriver();
	   //maximize the browser
		  driver.manage().window().maximize();
	   //implicit wait statement
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));	  
	  //navigate to application
		  driver.get("https://www.flipkart.com/");
		  Thread.sleep(3000);
		 
	  //identify search tf and pass text
		  driver.findElement(By.name("q")).sendKeys("mobile" + Keys.ENTER);
		  Thread.sleep(3000);

	  //Fetching parent window id
		  String pwid = driver.getWindowHandle();
		  
	  //click on product name link
		  driver.findElement(By.xpath("//div[text()='IQOO Z10X 5G (Ultramarine, 128 GB)']")).click();
		  Thread.sleep(3000);

	  //Fetching all window id's
		  Set<String> wids = driver.getWindowHandles();
		  
	  //iterate all window id's
		  for(String s : wids) {
			  //switch to window
			    driver.switchTo().window(s);
			  //Give condition to stop the driver control and perform the action
			    if (driver.getTitle().contains("IQOO Z10X 5G (128 GB Storage, 6 GB RAM)")) {
			    	//click on add to cart button
			    	  driver.findElement(By.xpath("//button[text()='Add to cart']")).click();
			    	  Thread.sleep(2000);
			    }
		  }
		//switch to parent window
		  driver.switchTo().window(pwid);	
	 	  Thread.sleep(2000);

	 	//Fetch parent  window title
	 	  System.out.println("parent window title:" + driver.getTitle());
	 	  
	 	//close browser
	 	  driver.quit();
		}
	}
