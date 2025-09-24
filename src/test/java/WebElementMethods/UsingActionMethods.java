package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingActionMethods {

	public static void main(String[] args) throws InterruptedException {
		
		//Launch the browser
		WebDriver driver=new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//Navigate to an application
		driver.get("https://demowebshop.tricentis.com/");
		
		//Identify the search TF by using sendkeys and clear action
		 WebElement search = driver.findElement(By.name("q"));
		 search.sendKeys("mobile");
		 Thread.sleep(3000);
		 
		 search.clear();
		 search.sendKeys("computers");
		 Thread.sleep(3000);
		 
		 //Identify search button by using submit action
		 driver.findElement(By.xpath("//input[@type=\"submit\"]")).submit();
		 Thread.sleep(3000);
		 
		 //Identify check box
		 driver.findElement(By.id("As")).click();
		 Thread.sleep(3000);
		 
		 driver.findElement(By.id("Isc")).click();
		 Thread.sleep(3000);
		 
		 driver.findElement(By.id("Sid")).click();
		 Thread.sleep(3000);
		 
		 //Identify the search button
		 driver.findElement(By.xpath("//input[contains(@class,\" search-button\")]")).click();
		 Thread.sleep(5000);
		 
		 //close the browser
		 driver.quit();
		
	

	}

}
