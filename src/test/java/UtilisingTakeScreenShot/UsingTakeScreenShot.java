package UtilisingTakeScreenShot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class UsingTakeScreenShot {

	public static void main(String[] args) throws IOException, InterruptedException {
		//Launch the browser
				WebDriver driver=new ChromeDriver();
				
				//Maximise the window
				driver.manage().window().maximize();
				
				//Implicit wait
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
				
				//Navigate to an application
				driver.get("https://www.swiggy.com/restaurants");
				
				Thread.sleep(3000);
				
				//Takes the screenshot of the web page
				
				//Step1: downcast takesscreenshot<<i>> with the webdriver<<i>> ref variable 
				TakesScreenshot ts=(TakesScreenshot)driver;
				
				//Step2:Take the Screenshot and store it in temp file
				File src = ts.getScreenshotAs(OutputType.FILE);
				
				//Step3: Create a new empty File
				File dest= new File("./Yogitha/Swiggy.png");
				
				//step4: Copy the screenshot from src to dest
				
				FileUtils.copyFile(src, dest);
				
				
				//close the browser
				driver.quit();

	}

}
