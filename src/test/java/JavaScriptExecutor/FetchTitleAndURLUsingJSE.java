package JavaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchTitleAndURLUsingJSE {

	public static void main(String[] args) throws InterruptedException {
		//Launch the browser
		WebDriver driver= new ChromeDriver();
		
		//Maximize thre window
		driver.manage().window().maximize();
		
		//Implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//Navigate to an application
		driver.get("https://www.flipkart.com/");
		Thread.sleep(3000);
		
		//DownCast the JSE by WB ref Variable
		JavascriptExecutor js=(JavascriptExecutor) driver;
		
		
		//fetch the title
		System.out.println(js.executeScript("return document.title"));
		
		
		//Fetch the URL
		System.out.println(js.executeScript("return document.URL"));
		Thread.sleep(3000);
		
		//Refresh the Webpage
		js.executeScript("history.go(0)");
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();

	}

}
