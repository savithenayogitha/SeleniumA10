package HTML;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingRelativePath {

	public static void main(String[] args) throws InterruptedException {
		//Launching the browser
		WebDriver driver = new ChromeDriver();
				
		//maximise the window
		driver.manage().window().maximize();
		
		//Navigate to an application
		driver.get("file:///C:/Users/Savit/OneDrive/Desktop/SampleLoginWebPage.html");
		Thread.sleep(3000);
		
		//identify the username textfield and pass the text
		driver.findElement(By.xpath("//input[1]")).sendKeys("Selenium");
		Thread.sleep(3000);
		
		//identify the password textfield and pass the text
		driver.findElement(By.xpath("//input[2]")).sendKeys("abcd1234");
		Thread.sleep(3000);
		
		//identify forgotten password link and click on it
		driver.findElement(By.xpath("//a")).click();
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();

	}

}
