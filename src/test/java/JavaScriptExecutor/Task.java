package JavaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task {

	public static void main(String[] args) throws InterruptedException {
		//Launch the browser
				WebDriver driver=new ChromeDriver();
						
				//maximize the window
				driver.manage().window().maximize();
						
				//Implicit wait
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
				
				//Navigate to an application
				driver.get("https://demoapps.qspiders.com/ui/button/buttonDisabled?sublist=4");
				Thread.sleep(3000);
				
				//Identify the  disabled element and click on it
				
				WebElement check = driver.findElement(By.id("submit"));
				
				JavascriptExecutor js = (JavascriptExecutor)driver;
				js.executeScript("arguments[0].checked= true",check);
				Thread.sleep(3000);
				
				//close the browser
				driver.quit();
	}

}
