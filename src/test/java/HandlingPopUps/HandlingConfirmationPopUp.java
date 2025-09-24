package HandlingPopUps;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingConfirmationPopUp {

	public static void main(String[] args) throws InterruptedException {
		//Launch the browser
		WebDriver driver= new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//Navigate to an application
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		
		//Identify js confirm button and click on it
	    driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
		Thread.sleep(3000);
		
		//Switch to the confirmation popups
		Alert al = driver.switchTo().alert();
		System.out.println(al.getText());
		al.dismiss();
		Thread.sleep(3000);
		
		//Identify the result and print the text
		WebElement res = driver.findElement(By.id("result"));
		System.out.println(res.getText());
		
		//close the browser
		driver.quit();
		
		
	
	}

}
