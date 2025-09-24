package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingIndependentAndDependentXpath {

	public static void main(String[] args) throws InterruptedException {
		//Launch the browser
		WebDriver driver =new ChromeDriver();
						
		//maximize the window
		driver.manage().window().maximize();
						
        //navigate to the application
		driver.get("https://www.flipkart.com/");
		Thread.sleep(3000);
		
		//identify search Tf and the pass the text
		driver.findElement(By.name("q")).sendKeys("toys" + Keys.ENTER);
		Thread.sleep(3000);
		
		//identify the price and print
		WebElement price = driver.findElement(By.xpath("//a[contains(text(),'KOBBET p')]/../a[@class=\"DMMoT0\"]/div/div[@class=\"Nx9bqj\"]"));
		System.out.println(price.getText());
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();

	}

}
