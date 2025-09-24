package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingGettersMethods {

	public static void main(String[] args) throws InterruptedException {
		
		//Launch the browser
		WebDriver driver=new ChromeDriver();
		
		//maximize the window 
		driver.manage().window().maximize();
		
		//Navigate to an application
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		
		WebElement text = driver.findElement(By.xpath("//a[contains(text(),\"Fo\")]"));
		//Fetch the text
		System.out.println("visible text :"+text.getText());
		Thread.sleep(3000);
		
		//Fetch the tagname
		System.out.println("tagname:"+text.getTagName());
		
		//Fetch the attribute value
		System.out.println("Attribute value:"+text.getAttribute("id"));
		
		
		//Fetch the size of the element
		System.out.println("size (Dimension class) of the element:"+text.getSize());
		
		
		//Fetch the location of the element
		System.out.println("Location (point class) of the element:"+text.getLocation());
		
		
		//Fetch the size and Loc of the element
		System.out.println(text.getRect().getDimension());
		System.out.println(text.getRect().getPoint());
		
		
		//Fetch the css value of the element
		System.out.println(text.getCssValue("color"));
	
		
		//Close the browser
		driver.quit();
	}

}
