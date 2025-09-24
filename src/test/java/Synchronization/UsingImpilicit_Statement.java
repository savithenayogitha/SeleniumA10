package Synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingImpilicit_Statement {

	public static void main(String[] args) throws InterruptedException {
		        //Launch the browser
				WebDriver driver=new ChromeDriver();
				
				//Maximize the window
				driver.manage().window().maximize();
				
				//Implicit Wait Statement
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
				
				//Navigate to an application
				driver.get("https://www.shoppersstack.com/");
				
				
				//Identify login button and click
				driver.findElement(By.id("loginBtn")).click();
				
				
				//close the browser
				driver.quit();
	}

}
