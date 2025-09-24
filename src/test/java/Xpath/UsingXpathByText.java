package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathByText {

	public static void main(String[] args) throws InterruptedException {
		//Launch the browser
		WebDriver driver= new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//navigate to an application
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		
		//Identify header and print the text
		WebElement header = driver.findElement(By.xpath("//h2"));
		System.out.println(header.getText());
		
		//Identify the username textfield using xpath by attribute and pass the text
		driver.findElement(By.xpath("//input[@data-testid=\"royal-email\"]")).sendKeys("Selenium");
		
		//Identify the pswd tf using xpath attribute and pass the text
		driver.findElement(By.xpath("//input[@type=\"password\"]")).sendKeys("ABCD1233");
		Thread.sleep(3000);
		
		//Identify the login button using xpath by text and click on it
		driver.findElement(By.xpath("//button[text()='Log in']")).click();
		
		//close the browser
		driver.quit();

	}

}
