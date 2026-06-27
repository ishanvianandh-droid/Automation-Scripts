package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {
	@FindBy(id="gender-female")
	private WebElement radiobttn;
	
	@FindBy(id="FirstName")
	private WebElement Fnametf;
	
	@FindBy(id="LastName")
	private WebElement Lnametf;
	
	@FindBy(id="Email")
	private WebElement Email;
	
	@FindBy(id="Password")
	private WebElement urpasswd;
	
	@FindBy(id="ConfirmPassword")
	private WebElement confpasswd;
	
	@FindBy(id="register-button")
	private WebElement regbttn;
	
	//initialization using constructor
	public RegisterPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	 //getter Methods

	public WebElement getRadiobttn() {
		return radiobttn;
	}

	public WebElement getFnametf() {
		return Fnametf;
	}

	public WebElement getLnametf() {
		return Lnametf;
	}

	public WebElement getEmail() {
		return Email;
	}

	public WebElement getUrpasswd() {
		return urpasswd;
	}

	public WebElement getConfpasswd() {
		return confpasswd;
	}

	public WebElement getRegbttn() {
		return regbttn;
	}
	
	

}
