package HandlingAutoSuggestions;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchAlltheSugg {

	public static void main(String[] args) throws InterruptedException {
		//Launch the browser
				WebDriver driver=new ChromeDriver();
				
				//Maximize the window
				driver.manage().window().maximize();
				
				//implicit wait Statement
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
				
				//Navigate to an application
				driver.get("https://www.google.com/");
				
				//identify Search element and pass value
				driver.findElement(By.name("q")).sendKeys("sel");
				Thread.sleep(3000);
				
				//Identify multiple sugg
				 List<WebElement> sugg = driver.findElements(By.xpath("//span[contains(text(),'sel')]"));
				 for(WebElement ele:sugg) {
					 System.out.println("All the Suggestions:"+ele.getText());
				 }
				 Thread.sleep(3000);
				 
				//close the browser
				 driver.quit();
	}

}
