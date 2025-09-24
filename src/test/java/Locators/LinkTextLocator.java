package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkTextLocator {

	public static void main(String[] args) throws InterruptedException {
		//Launch the browser
		WebDriver driver=new ChromeDriver();
		
		//maximize the window 
		driver.manage().window().maximize();
		
		//navigate to the application
		driver.get("https://www.facebook.com/");
		Thread.sleep(2000);
		
		//Identify the forgotten password link and click on it
		driver.findElement(By.linkText("Forgotten password?")).click();
		Thread.sleep(2000);
		
		// close the browser
		driver.quit();

	}

}
