package HandlingWindows;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class CreatingNewWindowAndTab {

	public static void main(String[] args) throws InterruptedException {

		//Launch the browser
		WebDriver driver=new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3000));
		
		//Navigate to the application
		driver.get("https://www.swiggy.com/restaurants");
		Thread.sleep(3000);	
		
		//Create a new window
		driver.switchTo().newWindow(WindowType.WINDOW);
		Thread.sleep(3000);
		
		//Create a new tab
		driver.switchTo().newWindow(WindowType.TAB);
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();

	}

}
