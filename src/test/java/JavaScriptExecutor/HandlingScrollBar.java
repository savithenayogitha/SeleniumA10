package JavaScriptExecutor;

import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingScrollBar {

	public static void main(String[] args) throws InterruptedException {
		
		//Launch the browser
		WebDriver driver= new ChromeDriver();
		
		//Maximise the window
		driver.manage().window().maximize();
		
		//Implicit wait 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//Navigate to an application
		driver.get("https://www.amazon.in/");
		Thread.sleep(3000);
		
		//Scroll the webpage using hardcoded coordinates
		//step 1: Downcast JSE with webdriver ref variable
		JavascriptExecutor js =(JavascriptExecutor) driver;
		
		//Step 2: Execute java script code 
		js.executeScript("window.scrollBy(0,700)");
		Thread.sleep(3000);
		
		//scroll the webpage using element coordinates
		WebElement ele = driver.findElement(By.xpath("//div[contains(text(),'Ma')]"));
		int xaxis = ele.getLocation().getX();
		int yaxis = ele.getLocation().getY();
		
		//js.executeScript("window.scrollBy("+xaxis+","+yaxis+")");
		
		//scroll the webpage using element ref variable
		js.executeScript("arguments[0].scrollIntoView(true)",ele);
		
		//scroll till bottom of the webpage
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		
		Thread.sleep(3000);
		
		//scroll till top of the webpage
		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
		Thread.sleep(3000);
		
		
		
		//close the browser
		driver.quit();
		

	}

}
