package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingIdLocator {
	public static void main(String[] args) throws InterruptedException {
		//Launching the browser
		WebDriver driver = new ChromeDriver();
		
		//maximise the window
		driver.manage().window().maximize();
				
		//navigate to the url
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		
		//Identify the username Textfield and pass the text
		driver.findElement(By.id("email")).sendKeys("Selenium");
		Thread.sleep(3000);
		
		//Identify the Password textfield and pass the text
		driver.findElement(By.id("pass")).sendKeys("abcd1234");
		Thread.sleep(3000);
		
		//Identify login button and click on it
		driver.findElement(By.name("login")).click();
		Thread.sleep(3000);
		
		//Close the browser
		driver.quit();

	}


}
