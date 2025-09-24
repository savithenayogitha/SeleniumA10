package UsingActionsClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingDragAndDrop {

	public static void main(String[] args) throws InterruptedException {
		//Launch the browser
		WebDriver driver=new ChromeDriver();
								
		//Maximize the window
		driver.manage().window().maximize();
								
		//implicit wait Statement
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//navigate to an application
		driver.get("https://demo.guru99.com/test/drag_drop.html");
		
		//Identify the drag and drop  elements
		WebElement drag1 = driver.findElement(By.xpath(" //a[text()=' 5000 ']"));
		WebElement drop1 = driver.findElement(By.id("amt7"));
		Actions act = new Actions(driver);
		act.dragAndDrop(drag1, drop1).perform();
		Thread.sleep(3000);
		
		WebElement drag2 = driver.findElement(By.xpath("//a[text()=' BANK '] "));
		WebElement drop2 = driver.findElement(By.id("bank"));
		act.dragAndDrop(drag2, drop2).perform();
		Thread.sleep(3000);
		
		WebElement drop3 = driver.findElement(By.id("amt8"));
		act.dragAndDrop(drag1, drop3).perform();
		Thread.sleep(3000);
		
		WebElement drag4 = driver.findElement(By.xpath("//a[text()=\" SALES \"]"));
		WebElement drop4 = driver.findElement(By.id("loan"));
		act.dragAndDrop(drag4, drop4).perform();
		Thread.sleep(3000);
		
		WebElement text = driver.findElement(By.xpath("//a[text()=\"Perfect!\"]"));
		System.out.println(text.getText());
		
		//close the browser
		driver.quit();
		
		
	}

}
