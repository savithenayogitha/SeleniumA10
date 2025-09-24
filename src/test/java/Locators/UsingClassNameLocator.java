package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingClassNameLocator {

	public static void main(String[] args) throws InterruptedException {
		
		//launch the browser
		WebDriver driver=new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Navigate to the application
		driver.get("https://www.facebook.com/");
		Thread.sleep(2000);
		
		//identify the username textfield and pass the text
		driver.findElement(By.className("_6luy")).sendKeys("selenium");
		
		//identify the password textfield and pass the text
		driver.findElement(By.className("_9npi")).sendKeys("abcd1234");
		
		//identify the Login button and click on it
		driver.findElement(By.className("_4jy6")).click();
		Thread.sleep(2000);
		
		
		
		
		//close the browser
		driver.quit();

	}

}
