package HTML;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingFacebook {

	public static void main(String[] args) throws InterruptedException {
		//Launching the browser
		WebDriver driver=new ChromeDriver();
		
		//maximise the window
		driver.manage().window().maximize();
		
		//navigate to the url
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		
		//identify the username textfield
		WebElement un=driver.findElement(By.xpath("(//input)[3]"));
		un.sendKeys("Prabhas");
	    Thread.sleep(3000);
	    
	  //Close the browser
	    driver.quit();
				
	}

}
