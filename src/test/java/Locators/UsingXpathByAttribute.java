package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathByAttribute {

	public static void main(String[] args) throws InterruptedException {
		
		//launch the browser
		WebDriver driver= new ChromeDriver();
				
		//maximize the window
		driver.manage().window().maximize();
		
		//navigate to an application
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		
		//identify the username textfield and pass the text
		driver.findElement(By.xpath("//input[@placeholder=\"Email address or phone number\"]")).sendKeys("Selenium");
		Thread.sleep(3000);

		//identify the password textfield and pass the text
		driver.findElement(By.xpath("//input[@type=\"password\"]")).sendKeys("abcd123");
		Thread.sleep(3000);

		
		//identify the Login button and click on it
		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
		Thread.sleep(3000);

		//close the browser
		driver.quit();
	}

}
