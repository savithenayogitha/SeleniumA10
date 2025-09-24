package HandlingFrames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingFramesUsingIdValue {

	public static void main(String[] args) throws InterruptedException {
		
		//Launch the browser
		WebDriver driver= new ChromeDriver();
		
		//maximise the window
		driver.manage().window().maximize();
		
		//Implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//Navigate to an application
		driver.get("https://www.zomato.com/Restaurents/reviews");
		
		//Identify the login element
		driver.findElement(By.linkText("Log in")).click();
		Thread.sleep(3000);
		
		//switch the driver control to the frame
		driver.switchTo().frame("auth-login-ui");
		Thread.sleep(3000);
		
		//Identify the phno tf
		driver.findElement(By.xpath("//input[@type=\"number\"]")).sendKeys("7094038120");
		Thread.sleep(3000);
		
		//Identify quit icon
		driver.findElement(By.xpath("//i[@class=\"sc-rbbb40-1 cLEXmC sc-re4bd0-1 bKymEa\"]")).click();
		Thread.sleep(3000);
		
		//switch to main page
		driver.switchTo().defaultContent();
		Thread.sleep(3000);
		
		//Identify the reviews text
		WebElement text = driver.findElement(By.linkText("Reviews"));
		System.out.println(text.getText());
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();
		
	}

}
