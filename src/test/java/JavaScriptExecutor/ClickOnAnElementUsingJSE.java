package JavaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickOnAnElementUsingJSE {

	public static void main(String[] args) throws InterruptedException {
		//Launch the browser
		WebDriver driver=new ChromeDriver();
				
		//maximize the window
		driver.manage().window().maximize();
				
		//Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//Navigate to an application
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		
		//Identify the text field and Pass the text
		WebElement untf = driver.findElement(By.id("email"));
		WebElement login = driver.findElement(By.name("login"));
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].value=arguments[1]",untf,"selenium");
		Thread.sleep(3000);
		
		js.executeScript("arguments[0].click()",login);
		Thread.sleep(5000);
		
		//close the browser
		driver.quit();
		
		
	}

}
