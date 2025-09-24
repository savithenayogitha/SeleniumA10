package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingvalidationMethods {

	public static void main(String[] args) throws InterruptedException {
		        //Launch the browser
				WebDriver driver=new ChromeDriver();
				
				//maximize the window 
				driver.manage().window().maximize();
				
				//Navigate to an application
				driver.get("https://www.flipkart.com/");
				Thread.sleep(3000);
				
				//Identify search TF
				WebElement searchTF = driver.findElement(By.name("q"));
				
				//Check whether search TF is displayed on the webpage
				if(searchTF.isDisplayed()) {
					searchTF.sendKeys("mobile");
					Thread.sleep(3000);
				}
				else {
					System.out.println("Element is not displayed on the webpage");
				}
				
				//identify Search Icon
				WebElement searchIc = driver.findElement(By.xpath("//*[name()='svg'][@height=\"24\"]"));
				Thread.sleep(3000);
				//check whether search icon is enabled if enabled click on it
				if(searchIc.isEnabled()) {
					searchIc.click();
					
				}
				else {
					System.out.println("Element is not enabled on web page");
				}
				
				//Identify Apple Check box
				WebElement checkbox = driver.findElement(By.xpath("//div[text()='Apple']/../div[@class=\"XqNaEv\"]"));
				
				//click on checkbox
				checkbox.click();
				Thread.sleep(3000);
				
				//check whether checkbox is selected
				if(checkbox.isSelected()) {
					System.out.println("checkbox is selected");
				}
				else {
					System.out.println("checkbox is not selected");
					
				}
				
				//close the browser
				driver.quit();
	}

}
