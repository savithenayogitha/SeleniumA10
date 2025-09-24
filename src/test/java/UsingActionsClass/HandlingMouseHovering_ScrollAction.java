package UsingActionsClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingMouseHovering_ScrollAction {

	public static void main(String[] args) throws InterruptedException {
		//Launch the browser
		WebDriver driver=new ChromeDriver();
						
		//Maximize the window
		driver.manage().window().maximize();
						
		//implicit wait Statement
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//Navigate to an application
		driver.get("https://www.amazon.in/");
		
		//Identify Prime button
		WebElement prime = driver.findElement(By.xpath("//span[text()='Prime']"));
		
		//create object for action class
		Actions act = new Actions(driver);
		
		//Mouse hover action and click on it
		act.moveToElement(prime).perform();
		Thread.sleep(3000);
		
		driver.findElement(By.linkText("Join Prime Now")).click();
		
		//scroll by amount action
		act.scrollByAmount(0, 700).perform();
		
		Thread.sleep(3000);
		 
		//Identify element and Scroll to element
		WebElement ele = driver.findElement(By.xpath("//p[contains(text(),'Enjoy S')]"));
		
		act.scrollToElement(ele).perform();
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();

	}

}
