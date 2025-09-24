package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingAbsoluteAndRelativeXpath {

	public static void main(String[] args) throws InterruptedException {
		
		//launch the browser
		WebDriver driver= new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//navigate to the application
		driver.get("file:///C:/Users/Savit/OneDrive/Desktop/SampleLoginWebPage.html");
		Thread.sleep(3000);
		
		//identify the username element using absolute path
		driver.findElement(By.xpath("./html/body/input[1]")).sendKeys("selenium");
		Thread.sleep(3000);
		
		//identify the password element using absolute path
		driver.findElement(By.xpath("./html/body/input[2]")).sendKeys("abcd1234");
		Thread.sleep(3000);
		
		//identify forgotten password link and click on it using relative path
		driver.findElement(By.xpath("//a")).click();
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();

	}

}
