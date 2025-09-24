package Tasks;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Task2 {

	public static void main(String[] args) throws IOException, InterruptedException {
		
		//Launch the browser
		WebDriver driver=new ChromeDriver();
		
		//Maximize the window
		driver.manage().window().maximize();
		
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		
		//Navigate to an application
		driver.get("https://www.shoppersstack.com/");
		Thread.sleep(3000);
		
		//Identify the kids element
		WebElement kids = driver.findElement(By.id("kids"));
		
		
		//create object for action class
		Actions act=new Actions(driver);
		
		//Mouse Hover on kids element
		act.moveToElement(kids).perform();
		Thread.sleep(3000);
		
		//Identify Tshirt and click on it
		driver.findElement(By.xpath("//a[text()=\"T-Shirts\"]")).click();
		Thread.sleep(3000);
		
		//Identify the image and click on it 
		driver.findElement(By.xpath("//img[@alt=\"Boys Printed Pure Cotton T Shirt \"]")).click();
		Thread.sleep(3000);
		
		//Identify description element and click on it
		driver.findElement(By.id("compare")).click();
		
		
		//Switch to parent window
		String pwid = driver.getWindowHandle();
		Thread.sleep(3000);
		
		Set<String> wids = driver.getWindowHandles();
		  
		
		//iterate all window id's
		  for(String s : driver.getWindowHandles()) {
			  //switch to window
			    driver.switchTo().window(s);
			    String title = driver.getTitle();
			    if(title.toLowerCase().contains("amazon")) {
			    	break;
			    }
		  }
		  Thread.sleep(3000);
			    
		  driver.manage().window().maximize();
		  
		  driver.findElement(By.id("twotabsearchtextbox")).sendKeys("mobile"+Keys.ENTER);
		
		//Takesscreenshot
		TakesScreenshot tks=(TakesScreenshot)driver;
		File src = tks.getScreenshotAs(OutputType.FILE);
		File dest = new File("./sstack/task.png");
		FileUtils.copyFile(src, dest);
		
		//close all the windows
		driver.quit();
		
		
		
	       
	    

	}

	}
