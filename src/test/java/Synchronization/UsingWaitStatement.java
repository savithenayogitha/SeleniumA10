package Synchronization;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingWaitStatement {

	public static void main(String[] args) throws InterruptedException {
		
		//Launch the browser
		WebDriver driver=new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Navigate to an application
		driver.get("https://www.shoppersstack.com/");
		Thread.sleep(10000);
		
		//Identify login button and click
		driver.findElement(By.id("loginBtn")).click();
		
		Thread.sleep(2000);
		
		//close the browser
		driver.quit();
		

	}

}
