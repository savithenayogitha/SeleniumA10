package HandlingPopUps;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TaskPopup {

	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//navigate to an application
		driver.get("https://www.makemytrip.com/");
		Thread.sleep(3000);
		
		//Identify cross
		driver.findElement(By.xpath("//span[@class=\"commonModal__close\"]")).click();
		Thread.sleep(3000);
		
		//Identify small cross
		driver.findElement(By.xpath("//span[@class=\"styles__Close-sc-1bytt3z-0 kezeYI\"]")).click();
		Thread.sleep(3000);
		
		//Identify the from tf and pass the text
		driver.findElement(By.id("fromCity")).sendKeys("Hyderabad");
		Thread.sleep(3000);
		
		//Identify the suggestion
		driver.findElement(By.id("react-autowhatever-1-section-0-item-0")).click();
		Thread.sleep(3000);
		
		//Identify to tf and pass the text
		driver.findElement(By.id("toCity")).sendKeys("Mumbai");
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//span[text()=\"Mumbai\"]")).click();
		Thread.sleep(3000);
		
		//Identify calender
		//driver.findElement(By.id("departure")).click();
		//Thread.sleep(3000);
		
		driver.findElement(By.xpath("//p[text()=\"8\"][1]")).click();
		Thread.sleep(3000);
		
		//Identify the return calendar
		driver.findElement(By.xpath("//span[text()=\"Return\"]")).click();
		
		driver.findElement(By.xpath("//p[text()=\"9\"][1]")).click();
		
		//close the browser
		driver.quit();
		
		
		

	}

}
