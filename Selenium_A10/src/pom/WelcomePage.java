package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

//import net.bytebuddy.dynamic.DynamicType.Builder.MethodDefinition.ParameterDefinition.Initial;

public class WelcomePage {
	
	//declaration of webelements
	
	@FindBy(linkText = "Register")
		private WebElement reglink;
	
	@FindBy(linkText ="Log in")
	  private WebElement loginlink;
	
	@FindBy(id="small-searchterms")
	private WebElement searchtf;
	
	@FindBy(xpath = "//input[@value='Search']")
	private WebElement sbutton;

	
	//initialization using constructor
	public WelcomePage(WebDriver driver) {
	PageFactory.initElements(driver,this);
}

	//calling getter methods
	public WebElement getReglink() {
		return reglink;
	}


	public WebElement getLoginlink() {
		return loginlink;
	}


	public WebElement getSearchtf() {
		return searchtf;
	}


	public WebElement getSbutton() {
		return sbutton;
	}
	
	
	
}