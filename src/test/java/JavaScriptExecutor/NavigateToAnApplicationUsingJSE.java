package JavaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigateToAnApplicationUsingJSE {

	public static void main(String[] args) throws InterruptedException {
		//Launch the browser
		WebDriver driver = new ChromeDriver();
		
		//maximize the window
				driver.manage().window().maximize();
						
		//Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
				
		//Navigate to an application
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		js.executeScript("window.location=arguments[0]","https://www.flipkart.com/");
		Thread.sleep(3000);
		
		driver.quit();
		
		
				
				
	}

}
