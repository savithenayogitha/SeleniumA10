package BaseClassUtility;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class BaseClass1 {
	
	@BeforeSuite
	public void bs() {
		System.out.println("BS-Connect DataBase");
	}
	@BeforeTest
	public void bt() {
		System.out.println("BT-Parallel Distribution");
	}
	//Launch the browser
	WebDriver driver=new ChromeDriver();
	@BeforeClass
	public void bc() throws InterruptedException {
		
		//maximize the window
		driver.manage().window().maximize();
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//Navigate to an application
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
	}
	@BeforeMethod
	public void bm() throws InterruptedException {
		//Identify the username
		driver.findElement(By.id("email")).sendKeys("Selenium");
		Thread.sleep(3000);
		//Identify the pswd
		driver.findElement(By.id("pass")).sendKeys("abc@123");
		Thread.sleep(3000);
		//Identify the login btn
		driver.findElement(By.name("login")).click();
		Thread.sleep(3000);
		//Identify the text
		//driver.findElement(By.xpath("//h2"));
	}
	@AfterMethod
	public void am() {
		System.out.println("AM-Logout");
	}
	@AfterClass
	public void ac() {
		//Quit the browser
		driver.quit();
	}
	@AfterTest
	public void at() {
		System.out.println("AT-Parallel Distribution");
	}
	@AfterSuite
	public void as() {
		System.out.println("AS-Disconnect DataBase");
	}
	

}
