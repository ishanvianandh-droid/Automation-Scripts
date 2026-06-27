package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	@FindBy(id="Email")
	private WebElement mail;
	
	@FindBy(id="Password")
	private WebElement psswd;
	
	@FindBy(xpath = "//input[@value='Log in']")
	private WebElement loginbttn;
	
	//initialization
	public LoginPage(WebDriver driver) {
		PageFactory.initElements( driver,this);
	}
	
	//getter methods

	public WebElement getMail() {
		return mail;
	}

	public WebElement getPsswd() {
		return psswd;
	}

	public WebElement getLoginbttn() {
		return loginbttn;
	}
	

}
