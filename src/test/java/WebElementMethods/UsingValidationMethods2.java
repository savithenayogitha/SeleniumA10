package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingValidationMethods2 {
public static void main(String[] args) throws InterruptedException {
		
		//Launch the browser
		WebDriver driver=new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//Navigate to an application
		driver.get("https://demowebshop.tricentis.com/");
		
		WebElement radiobtn = driver.findElement(By.id("pollanswers-1"));
		radiobtn.click();
		Thread.sleep(3000); 
		
		if(radiobtn.isSelected()) {
			System.out.println("Button is selected");
		}
		else {
			System.out.println("Button is not selected");
		}
		
		//close the browser
		driver.quit();
}
}

