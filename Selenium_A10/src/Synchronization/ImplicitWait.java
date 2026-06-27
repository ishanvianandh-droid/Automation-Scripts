package Synchronization;

//import java.io.File;
import java.io.IOException;
import java.time.Duration;
//import java.time.LocalDateTime;

import org.openqa.selenium.By;
//import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitWait {

	public static void main(String[] args) throws IOException {
		 WebDriver driver=new ChromeDriver();
		 driver.manage().window().maximize();
	// String time = LocalDateTime.now().toString().replace(":", "-");
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
		 
		 //to open Shopperstack
		 driver.get("https://www.shoppersstack.com/");
		 //to click on any 1 product
		 driver.findElement(By.xpath("//span[text()='ORAL B']")).click();
		 //Send data to CheckDeliveryBox
		 driver.findElement(By.xpath("//input[@name='Check Delivery']")).sendKeys("560078");
		
	/*	//to take Screenshot of CheckDeliverBox
		    WebElement ele = driver.findElement(By.xpath("//input[@id='Check Delivery']"));
			File temp = ele.getScreenshotAs(OutputType.FILE);
			File perm=new File("./screenshots"+time+".png");
			org.openqa.selenium.io.FileHandler.copy(temp, perm);*/
			
		//to Click on Check Button
			 driver.findElement(By.xpath("//button[@id='Check']")).click();
		//to Capture the Error message
		    WebElement errormessage = driver.findElement(By.xpath("//p[@id='Check Delivery-helper-text']"));
		    System.out.println(errormessage.getText());
		  //to fetch the color from Styles
		    String color = driver.findElement(By.xpath("//p[@id='Check Delivery-helper-text']")).getCssValue("color");
		    System.out.println(color);

	}

}
