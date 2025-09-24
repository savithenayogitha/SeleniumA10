package HandlingPopUps;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingFileUploadUsingSendKeys {

	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//Navigate to an application
		driver.get("https://the-internet.herokuapp.com/upload");
        Thread.sleep(3000);
        
        //Identify the choose file button and pass the file
        driver.findElement(By.id("file-upload")).sendKeys("C:\\Users\\Savit\\OneDrive\\Desktop\\SQL");
        Thread.sleep(3000);

        //close the browser
        driver.quit();

	}

}
