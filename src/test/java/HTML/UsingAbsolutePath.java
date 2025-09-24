package HTML;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingAbsolutePath {

	public static void main(String[] args) throws InterruptedException {
		System.out.println("test");
		//Launching the browser
		WebDriver driver = new ChromeDriver();
		
		//maximise the window
		driver.manage().window().maximize();
		
		//navigate to the url
		driver.get("file:///C:/Users/Savit/OneDrive/Desktop/SampleLoginWebPage.html");
		Thread.sleep(3000);
		
		//identify the username textfield
		WebElement un=driver.findElement(By.xpath("./html/body/input[1]"));
		un.sendKeys("selenium");
		Thread.sleep(3000);
		
		//identify the password textfield
		WebElement pswd=driver.findElement(By.xpath("./html/body/input[2]"));
		pswd.sendKeys("abcd123");
		Thread.sleep(3000);
		
		//identify forgotten password link
		driver.findElement(By.xpath("./html/body/a")).click();
		Thread.sleep(3000);
		
		//Close the browser
		driver.quit();

	}

}
