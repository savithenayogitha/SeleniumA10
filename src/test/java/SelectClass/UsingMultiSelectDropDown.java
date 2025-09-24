package SelectClass;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class UsingMultiSelectDropDown {

	public static void main(String[] args) throws InterruptedException {
		 //Launch the browser
		WebDriver driver=new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//implicit wait Statement
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//Navigate to an application
		driver.get("https://demoapps.qspiders.com/ui/dropdown/multiSelect?sublist=1");
		
		//Identify the dd element
		WebElement dd = driver.findElement(By.id("select-multiple-native"));
		
		//Create an obj of select class
		Select s= new Select(dd);
		
		//select the option by index value and visible text
		s.selectByIndex(3);
		Thread.sleep(3000);
		s.selectByValue("Solid Gold Petite Micropave ");
		Thread.sleep(3000);
		s.selectByVisibleText("Pierced Owl Rose Gol...");
		Thread.sleep(3000);
		
		//Fetch all the options
		List<WebElement> options = s.getOptions();
		for(WebElement ele:options) {
		
		System.out.println("all the options:"+ele.getText());

	}
		//fetch all the selected options
		List<WebElement> selected = s.getAllSelectedOptions();
		for(WebElement ele:selected) {
			System.out.println("selected options:"+ele.getText());
		}
		//fetch the first selected option
		System.out.println("First Option:"+s.getFirstSelectedOption().getText());
		
		//deselect option
		s.deselectByIndex(3);
		Thread.sleep(3000);
		s.deselectByValue("Solid Gold Petite Micropave ");
		Thread.sleep(3000);
		s.deselectByVisibleText("Pierced Owl Rose Gol...");
		Thread.sleep(3000);
		
		//check whether dd is multi select dd
		System.out.println("Multi select DD:"+s.isMultiple());
		
		//close the browser
		driver.quit();
		

}
}
