package JavaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingDisaabledElement {

	public static void main(String[] args) throws InterruptedException {
		//Launch the browser
		WebDriver driver=new ChromeDriver();
				
		//maximize the window
		driver.manage().window().maximize();
				
		//Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//Navigate to an application
		driver.get("file:///C:/Users/Savit/OneDrive/Desktop/SampleLoginWebPage.html");
		Thread.sleep(3000);
		
		//Find the disabled element
		WebElement ele = driver.findElement(By.id("user"));
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].value=arguments[1]",ele,"selenium");
		Thread.sleep(3000);
		//js.executeScript("arguments[0].value=arguments",ele,"text");
		
		//Identify disabled login button
		WebElement button = driver.findElement(By.id("Login"));
		Thread.sleep(3000);
		
		//Enabling the button
		js.executeScript("arguments[0].checked=true",button); //("arguments[0].checked=true",ele)
		Thread.sleep(3000);
		
		button.click();
		
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();

	}

}
