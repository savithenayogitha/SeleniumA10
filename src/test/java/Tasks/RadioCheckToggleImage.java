package Tasks;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioCheckToggleImage {
	public static void main(String[] args) throws InterruptedException {
		// opening the browser
		WebDriver driver=new ChromeDriver();
		
		//maximize the browser
		driver.manage().window().maximize();
		
		//navigating to the application
		driver.get("https://demoapps.qspiders.com/ui/radio?sublist=0");
		Thread.sleep(20000);
		
		//inspecting the elements
		driver.findElement(By.id("attended_e")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.id("willin_b")).click();	
		Thread.sleep(2000);
		
		//click the continue button in radio button
		driver.findElement(By.xpath("//button[text()='Continue']")).click();	
		Thread.sleep(2000);
		
		//identify the element and click the checking the check box
		driver.findElement(By.xpath("//input[@id='domain_c']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@name='mode' and @id='mode_b']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("// input[@type='checkbox' and @id='mode_f']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		Thread.sleep(2000); 
		
		//togglebutton
		driver.findElement(By.xpath("//input[@id=\"togg\"]/..")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//button[text()='Place Order']")).click();
		Thread.sleep(2000);
		
		//closing the browser
		driver.quit();
		
		
	}


}
