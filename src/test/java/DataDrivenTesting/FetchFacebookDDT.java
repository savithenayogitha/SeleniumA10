package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchFacebookDDT {

	public static void main(String[] args) throws IOException, InterruptedException {
		
		//step1:convert physical file to java object
		FileInputStream fis=new FileInputStream("./src/test/resources/facebookdata.properties");
		
		//step2:create an object of properties
		Properties p =new Properties();
		
		//step3:load the data from java object to properties
		p.load(fis);
		
		//step4:fetch the data using key
		String b = p.getProperty("browser");
		String url = p.getProperty("url");
		String un = p.getProperty("username");
		String pswd = p.getProperty("password");
		String sec= p.getProperty("timeouts");
		
		//launch browser
		WebDriver driver=new ChromeDriver();
		
		//maximize
		driver.manage().window().maximize();
		
		//convert string timeout value to long
		long time = Long.parseLong(sec);
		
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(time));
		
		//navigate to an application
		driver.get(url);
		Thread.sleep(3000);
		
		//Identify username textfield
		driver.findElement(By.id("email")).sendKeys(un);
		Thread.sleep(3000);
		
		//Identify password textfield
		driver.findElement(By.id("pass")).sendKeys(pswd);
		Thread.sleep(3000);
		
		//Identify login button and click on it
		driver.findElement(By.name("login")).click();
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();
		
		

	}

}
