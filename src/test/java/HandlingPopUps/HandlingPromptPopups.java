package HandlingPopUps;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingPromptPopups {

	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//Navigate to an application
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		
		//Identify js prompt popup and click on it
		driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
		Thread.sleep(3000);
		
		//switch to prompt popup
		Alert al = driver.switchTo().alert();
		al.sendKeys("selenium");
		al.accept();
		Thread.sleep(3000);
		
		//fetch the result text and print it
		WebElement res = driver.findElement(By.id("result"));
		System.out.println(res.getText());
		
		//close the browser
		driver.quit();
	}

}
