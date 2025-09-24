package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingCssSelector {

	public static void main(String[] args) throws InterruptedException {

		//launch the browser
		WebDriver driver=new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//navigate to an application
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
		
		//identify the search textfield and pass the text
		driver.findElement(By.cssSelector("input[value='Search store']")).sendKeys("mobiles");
		Thread.sleep(3000);
		
		//identify search button and click on it
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();

	}

}
