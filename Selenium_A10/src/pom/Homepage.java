package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {
	
	@FindBy(partialLinkText = "BOOKS")
	private WebElement books;
	
	@FindBy(partialLinkText = "COMPUTERS")
	private WebElement comp;
	
	@FindBy(partialLinkText = "ELECTRONICS")
	private WebElement elec;
	
	
	
	
	
	//initialization
	public Homepage(WebDriver driver) {
		PageFactory.initElements( driver,this);
		
	}

	public WebElement getBooks() {
		return books;
	}

}
