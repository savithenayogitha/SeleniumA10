package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingNameLocator {

	public static void main(String[] args) throws InterruptedException {

		//Launching the browser
		WebDriver driver=new ChromeDriver();
		
		//Maximise the window
		driver.manage().window().maximize();
		
		//Navigate to the application
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(20000);
		
		//Identify the Name textfield and pass the text
		driver.findElement(By.name("name")).sendKeys("Yogitha");
		Thread.sleep(2000);
		
		//identify the Email Id textfield and pass the text
		driver.findElement(By.name("email")).sendKeys("Yogitha@gmail.com");
		Thread.sleep(2000);
		
		//Identify the password textfield and pass the text
		driver.findElement(By.name("password")).sendKeys("abcd1234");
		Thread.sleep(2000);
		
		//identify the register button and click on it
		//driver.findElement(By.className("disabled")).click();
		
		//close the browser
		driver.quit();
	}

}
