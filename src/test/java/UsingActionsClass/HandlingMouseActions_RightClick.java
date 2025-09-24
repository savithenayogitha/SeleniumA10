package UsingActionsClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingMouseActions_RightClick {

	public static void main(String[] args) throws InterruptedException {
		//Launch the browser
		WebDriver driver=new ChromeDriver();
				
		//Maximize the window
		driver.manage().window().maximize();
				
		//implicit wait Statement
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//Navigate to the application
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		
		//Identify right click element
		WebElement rightclick = driver.findElement(By.xpath("//span[text()='right click me']"));
		
		//create an object of actions class and right click on an element
		Actions act=new Actions(driver);
		
		act.contextClick(rightclick).perform();
		Thread.sleep(3000);
		
		//refresh
		driver.navigate().refresh();
		
		//Identify double click element and double click on element
		WebElement doubleclick = driver.findElement(By.xpath("//button[text()='Double-Click Me To See Alert']"));
		
		act.doubleClick(doubleclick).perform();
		Thread.sleep(3000);
		
		//Close the browser
		driver.quit();
	}

}
