package actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ClickAndHold {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://yonobusiness.sbi.bank.in/yonobusinesslogin");
		//to close the popup
		driver.findElement(By.xpath("//span[contains(@class,'ng-tns-')]")).click();
		//inspect WebElement
		driver.findElement(By.id("password")).sendKeys("shrdfgvhbjn");
		
		//inspect eyeIcon
		WebElement eyeIcon = driver.findElement(By.xpath("(//img[@class='ng-star-inserted'])[1]"));
		//1-->object of options class
		Actions act=new Actions(driver);
		act.clickAndHold(eyeIcon).pause(3000).release().perform();


	}

}
