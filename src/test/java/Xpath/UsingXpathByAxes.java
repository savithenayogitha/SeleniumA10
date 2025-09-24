package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathByAxes {

	public static void main(String[] args) throws InterruptedException {
		//Launch the browser
		WebDriver driver =new ChromeDriver();
								
		//maximize the window
		driver.manage().window().maximize();
								
		//navigate to the application
		driver.get("https://www.flipkart.com/");
		Thread.sleep(3000);
				
		//identify search Tf and the pass the text
		driver.findElement(By.name("q")).sendKeys("mobile" + Keys.ENTER);
		Thread.sleep(3000);
		
		//Identify dynamic element using ancestor and descendant axes
		WebElement price = driver.findElement(By.xpath("//div[contains(text(),'MOTOROLA g05 (F')]/ancestor::div[@class=\"yKfJKb row\"]/descendant::div[@class=\"Nx9bqj _4b5DiR\"]"));
		
		//using parent ad child axes
		//div[contains(text(),'MOTOROLA g05 (Fo')]/parent::div/parent::div
//		/child::div[@class="col col-5-12 BfVC2z"]/child::div/child::div
//	    /child::div[@class="Nx9bqj _4b5DiR"]
		
		//using following and preceding sibling
		//html/head/link/following-sibling::meta/following-sibling::script/preceding-sibling::link
		
		
		
		System.out.println(price.getText());
		
		//close the browser
		driver.quit();
		
		
				

	}

}
