package Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingTagNameLocator {

	public static void main(String[] args) throws InterruptedException {
		
		//Launch the browser
		WebDriver driver = new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//Navigate the application
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
		
		//identify all the links
		List<WebElement> links = driver.findElements(By.tagName("a"));
		
		
		//print the links
		for(WebElement ele:links) {
			System.out.println(ele.getText());
		}
		
		driver.quit();

	}

}
