package Synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UsingExplicitException {

	public static void main(String[] args) throws InterruptedException {
		
		 //Launch the browser
		WebDriver driver=new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Navigate to the application
		driver.get("https://www.shoppersstack.com/");
		
		//Implicit Wait Statement
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		
		
		//Identify the login button
	    WebElement login = driver.findElement(By.id("loginBtn"));
		
		//Explicit wait using Visibilty to element
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(login));
		
		login.click();
		
		//Explicit wait using title
		wait.until(ExpectedConditions.titleContains("ShoppersStack | Login"));
		
		System.out.println("Got the Title");
		
		//Identify email TF 
		driver.findElement(By.id("Email")).sendKeys("Selenium@gmail.com");
		
		//Identify pswd TF
		driver.findElement(By.id("Password")).sendKeys("abcd@123");
		
		//Identify login2 button
		WebElement login2 = driver.findElement(By.id("Login"));
		
		//Explicit wait using element to be clickable
		wait.until(ExpectedConditions.elementToBeClickable(login2));
		
		login2.click();
		
		Thread.sleep(3000);
		
		
		
		//close the browser
		driver.quit();

	}

}
