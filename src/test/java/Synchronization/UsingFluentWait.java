package Synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

import com.google.common.util.concurrent.FluentFuture;

public class UsingFluentWait {

	public static void main(String[] args) throws InterruptedException {
		 //Launch the browser
		WebDriver driver=new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Implicit wait statement
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		
		//Navigate to an application
		driver.get("https://demowebshop.tricentis.com/");
		
		//Identify the login link and click on it
		driver.findElement(By.linkText("Log in")).click();
		
		//Identify the email TF and pass value
		driver.findElement(By.id("Email")).sendKeys("abc@gmail.com");
		
		//Identify the pswd TF
		driver.findElement(By.id("Password")).sendKeys("selenium@12");
		
		//Identify the login button
		WebElement login = driver.findElement(By.xpath("//input[contains(@value,'L')]"));
		
		
		
		//fluent Wait
		FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver);
		 
		wait.withTimeout(Duration.ofSeconds(10));
		wait.pollingEvery(Duration.ofSeconds(1));
		wait.ignoring(Exception.class);
		
		//condition
		wait.until(ExpectedConditions.visibilityOf(login));
		login.click();

		Thread.sleep(3000);
		
		//close the browser
		driver.quit();

	}

}
