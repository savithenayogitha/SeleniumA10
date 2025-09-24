package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathByGroupIndexing {

	public static void main(String[] args) throws InterruptedException {
		//Launch the browser
		WebDriver driver =new ChromeDriver();
				
		//maximize the window
		driver.manage().window().maximize();
				
		//navigate to the application
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		
		//identify UN TF using group indexing
		driver.findElement(By.xpath("(//input)[3]")).sendKeys("selenium");
		
		//identify pswd TF using group indexing
		driver.findElement(By.xpath("(//input)[4]")).sendKeys("abcd123");
		
		//identify login button and click on it
		driver.findElement(By.xpath("//button")).click();
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();
		

	}

}
