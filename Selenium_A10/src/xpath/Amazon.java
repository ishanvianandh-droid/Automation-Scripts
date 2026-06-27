package xpath;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon {

	public static void main(String[] args) throws InterruptedException {
	 WebDriver driver=new ChromeDriver();
	 driver.manage().window().maximize();
	 driver.get("https://www.amazon.in/");
	 Thread.sleep(3000);
	 driver.findElement(By.xpath("//div[@class='nav-search-field ']/descendant::input")).sendKeys("i phone 17 pro max",Keys.ENTER);
	 Thread.sleep(3000);
	 List<WebElement> ele = driver.findElements(By.xpath("//span[contains(text(),'Apple iPhone 17 Pro')]"));
	 
	 for(WebElement list:ele) {
		 System.out.println(list.getText());
	 }
	 Thread.sleep(3000);
	 List<WebElement> prices = driver.findElements(By.xpath("//span[contains(text(),'iPhone ')]/../../../..//span[@class='a-price-whole']"));
	 for(WebElement price:prices) {
		 System.out.println(price.getText());
	 }
	 Thread.sleep(3000);
     List<WebElement> count = driver.findElements(By.tagName("span"));
     System.out.println(count.size());
	}

	
	

}
