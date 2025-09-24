package SearchContextMethods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandingMultipleWebElements {

	public static void main(String[] args) throws InterruptedException {
		//Launching the browser
		WebDriver driver = new ChromeDriver();
		
		//maximise the window
		driver.manage().window().maximize();
		
		//navigate to the url
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		
		//identify all the links
		List<WebElement> links = driver.findElements(By.xpath("//a"));
		
		//print the links
		for(WebElement ele:links) {
			System.out.println(ele.getText());
		}
		driver.quit();

	}

}
