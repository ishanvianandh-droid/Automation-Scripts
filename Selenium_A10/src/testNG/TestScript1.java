package testNG;

//import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

import pom.Homepage;

public class TestScript1 extends BaseClass{
	
	@Test
	public void clickOnBooks() {
		Homepage hp=new Homepage(driver);
		hp.getBooks().click();
		//driver.findElement(By.partialLinkText("BOOKS")).click();
		Reporter.log("Books are Displayed",true);
	}

}
