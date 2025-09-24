package HandlingFrames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingFramesUsingIndexAndWebElements {

	public static void main(String[] args) throws InterruptedException {
		//Launch the browser
		WebDriver driver=new ChromeDriver();
		
		//maximise the window
		driver.manage().window().maximize();
		
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//navigate to an application
		driver.get("https://demoapps.qspiders.com/ui/frames?sublist=0");
		Thread.sleep(3000);
		
		//switch to frame
		//driver.switchTo().frame(0);
		WebElement frame = driver.findElement(By.xpath("//iframe[@class=\"w-full h-96\"]"));
		driver.switchTo().frame(frame);
		Thread.sleep(3000);
		
		//Identify the username
		driver.findElement(By.id("username")).sendKeys("Selenium");
		Thread.sleep(3000);
		
		//Identify the password TF
		driver.findElement(By.id("password")).sendKeys("abc@123");
		Thread.sleep(3000);
		
		//Identify the login button
		driver.findElement(By.id("submitButton")).click();
		Thread.sleep(3000);
		
		//switch to main page
		driver.switchTo().defaultContent();
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();
		
		

	}

}
