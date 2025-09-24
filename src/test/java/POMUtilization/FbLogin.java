package POMUtilization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import POM.LoginPomPage;

public class FbLogin {

	public static void main(String[] args) throws InterruptedException {
		
		//Launch the browser
		WebDriver driver=new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Implicitly Wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//Navigate to an application
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(3000);
		
		//WebElement name = driver.findElement(By.id("name"));
		Thread.sleep(3000);
		//name.sendKeys("selenium");
		
		
		LoginPomPage l=new LoginPomPage(driver); 
		l.getNameTF().sendKeys("selenium");
		Thread.sleep(3000);
		
		driver.navigate().refresh();
		l.getNameTF().sendKeys("selenium");
		
		
	}

}
