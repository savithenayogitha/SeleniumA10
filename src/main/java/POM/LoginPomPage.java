package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPomPage {
	//Declaration
	@FindBy(id="name")
	private WebElement nameTF;
	
	@FindBy(name="email")
	private WebElement emailTF;
	
	@FindBy(name="password")
	private WebElement pswdTF;
	
	@FindBy(xpath="//button[text()='Register']")
	private WebElement registerbtn;
	
	//Initialization
	public LoginPomPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	//Utilization
	public WebElement getNameTF() {
		return nameTF;
	}

	public WebElement getEmailTF() {
		return emailTF;
	}

	public WebElement getPswdTF() {
		return pswdTF;
	}

	public WebElement getLoginbtn() {
		return registerbtn;
	}

}
