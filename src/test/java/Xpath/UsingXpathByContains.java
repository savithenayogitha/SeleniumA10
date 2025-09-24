package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathByContains {

	public static void main(String[] args) throws InterruptedException {
		//Launch the browser
		WebDriver driver =new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//navigate to the application
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		
		//identify the username tf using xpath contains and pass the text
		//driver.findElement(By.xpath("//input[contains(@data-testid,'royal-e')]")).sendKeys("selenium");
				
		//identify the pswd tf using xpath contains and pass the text
		//driver.findElement(By.xpath("//input[contains(@data-testid,'royal-p')]")).sendKeys("abcd12223");
		//Thread.sleep(3000);
				
		//identify the login button usind xpath contains text and click on it
		//driver.findElement(By.xpath("//button[contains(text(),'Log in')]")).click();
		
		//identify the forgotten password link and click on it 
		//using xpath by contains ---> using text
		driver.findElement(By.xpath("//a[contains(text(),'Fo')]")).click();
		Thread.sleep(3000);
		
		//identify tf and pass the phno
		//using xpath by contains ---> using attribute
		driver.findElement(By.xpath("//input[contains(@placeholder,'Email a')]")).sendKeys("6794502693");
		Thread.sleep(3000);
		
		//identify search button and click on it
		driver.findElement(By.xpath("//button[contains(text(),'S')]")).click();
		
		//close the browser
		driver.quit();
		
	}

}
