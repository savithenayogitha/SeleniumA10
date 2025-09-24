package UtilisingTakeScreenShot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Task {

	public static void main(String[] args) throws IOException, InterruptedException {
		//Launch the browser
		WebDriver driver= new ChromeDriver();
				
		//Maximise the window 
		driver.manage().window().maximize();
				
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
				
		//Navigate to an appliication
		driver.get("https://www.myntra.com/");
		Thread.sleep(3000);
				
		//identify the element
		WebElement women = driver.findElement(By.linkText("Women"));
				
		//MouseHover
		Actions act=new Actions(driver);
		act.moveToElement(women).perform();
		Thread.sleep(3000);
				
		WebElement dresses = driver.findElement(By.linkText("Dresses"));
			    
		act.click(dresses).perform();
		Thread.sleep(3000);
			    
		//Identify the dropdown
		WebElement dd = driver.findElement(By.xpath("//div[@class=\"sort-sortBy\"]"));
		WebElement option = driver.findElement(By.xpath("//label[text()=\"What's New\"]"));
		act.moveToElement(dd).click(option).perform();
		Thread.sleep(3000);
		
		//Take screenshot
		//Step1: downcast takesscreenshot<<i>> with the webdriver<<i>> ref variable 
		TakesScreenshot ts=(TakesScreenshot)driver;
				
		//Step2:Take the Screenshot and store it in temp file
		File src = ts.getScreenshotAs(OutputType.FILE);
		
		//Step3: Create a new empty File
		File dest= new File("./TaskScreenShot/Myntra.png");
		
		//step4: Copy the screenshot from src to dest
		FileUtils.copyFile(src, dest);
		Thread.sleep(3000);
		
		//fetch the text
		WebElement text = driver.findElement(By.xpath("//span[@class=\"product-discountedPrice\"]"));
		System.out.println("Price Of Dress:"+text.getText());
		
		//close the browser
		driver.quit();
			    
			

	}

	
}
