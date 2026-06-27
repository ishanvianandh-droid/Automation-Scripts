package practise;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazo {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://www.myntra.com/");
		 driver.findElement(By.xpath("//input[contains(@placeholder,'Search for products')]")).sendKeys("bags",Keys.ENTER);
		 //driver.findElement(By.xpath("//span[text()='Sign in']")).click();
		 List<WebElement> strikeRate = driver.findElements(By.xpath("(//h4[contains(.,'The Line Trolley')]/..//*[contains(text(),'Rs. ')])[2]"));
         for(WebElement strikeprice:strikeRate) {
        	 System.out.println(strikeprice.getText());
         }
         //driver.findElement(By.xpath("(//h3[contains(text(),'Nasher Miles')])[2]")).click();
	}

}
