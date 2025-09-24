package UtilisingTakeScreenShot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenShotOfAnElement {

	public static void main(String[] args) throws InterruptedException, IOException {
		//Launch the browser
		WebDriver driver= new ChromeDriver();
		
		//Maximise the window 
		driver.manage().window().maximize();
		
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//Navigate to an appliication
		driver.get("https://www.flipkart.com/");
		
		Thread.sleep(3000);
		
		//identify the web element
		WebElement flipkart = driver.findElement(By.xpath("//img[@title=\"Flipkart\"]"));
		
		//Take the Screenshot of the element
		File src = flipkart.getScreenshotAs(OutputType.FILE);
		
		//Create and empty folder
		 File dest = new File("./Elementss/Fk.png");
		 
		 //Copy src to dest
		 FileUtils.copyFile(src, dest);
		 
		 //close browser
		 driver.quit();

	}

}
