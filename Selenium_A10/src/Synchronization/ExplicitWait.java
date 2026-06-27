package Synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
		//to open Shopperstack
		 driver.get("https://www.shoppersstack.com/");
		 //to click on any 1 product
		 driver.findElement(By.xpath("//span[text()='ORAL B']")).click();
		 //Send data to CheckDeliveryBox
		 driver.findElement(By.xpath("//input[@name='Check Delivery']")).sendKeys("560078");
		 
		//to Click on Check Button[using explicit wait] 1--->create an object
		WebElement button = driver.findElement(By.xpath("//button[@id='Check']"));
		
		//2-->access explicit wait using webdriverwait
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(button));
		button.click();
		
		//to Capture the Error message
	    WebElement errormessage = driver.findElement(By.xpath("//p[@id='Check Delivery-helper-text']"));
	    System.out.println(errormessage.getText());
	  //to fetch the color from Styles
	    String color = driver.findElement(By.xpath("//p[@id='Check Delivery-helper-text']")).getCssValue("color");
	    System.out.println(color);
		

	}

}
