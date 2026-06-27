package assertion;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class ToLearnSoftAssert {
	
	@Test
	public void login() {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.linkText("Log in")).click();
		
		SoftAssert soft=new SoftAssert();
		soft.assertEquals(driver.getCurrentUrl(),"https://demowebshop.tricentis.com/ login");
		Reporter.log("Login Page is displayed",true);
		
		driver.findElement(By.id("Email")).sendKeys("aishanvi160903@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("Isha@123");
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		
		soft.assertEquals(driver.getCurrentUrl(),"https://demowebshop.tricentis.com/");
		Reporter.log("home page is displayed",true);
		soft.assertAll();
	}


}


