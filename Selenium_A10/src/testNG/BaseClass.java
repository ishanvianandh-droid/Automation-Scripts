package testNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class BaseClass {
	//we give driver as static as we dont have to create objects
	//base class example of polymorphism,abstraction
	public static WebDriver driver;
	
	//it includes all the steps till you open the application
	@BeforeClass
	public void openBrowser() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
	}
	//it includes all the login steps
	@BeforeMethod
	public void login() {
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys("aishanvi160903@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("Isha@123");
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
	}
	
	
	//it includes all the logout steps
	@AfterMethod
	public void logout() {
		driver.findElement(By.linkText("Log out")).click();
	}
	
	//it includes steps to close all browsers
	@AfterClass
	public void closeBrowser() {
		driver.quit();
	}

}
