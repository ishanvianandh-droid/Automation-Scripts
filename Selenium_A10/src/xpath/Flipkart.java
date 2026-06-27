package xpath;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flipkart {

	public static void main(String[] args) throws InterruptedException {
		 WebDriver driver=new ChromeDriver();
	     driver.manage().window().maximize();
	     //opening Flipkart app
	     driver.get("https://www.flipkart.com/");
	     Thread.sleep(3000);
	     //enter mobiles in search bar and enter
	     driver.findElement(By.xpath("(//input[contains(@title,'Search')])[1]")).sendKeys("mobiles",Keys.ENTER);
	     Thread.sleep(3000);
	     //click on bankOffer
	     driver.findElement(By.xpath("(//div[text()='Bank Offer'])[1]")).click();
	     Thread.sleep(6000);
	     //when clicked it goes to new window so Switch Handles
	     Set<String> allwinds = driver.getWindowHandles();
	 	for(String id:allwinds) {
	 		driver.switchTo().window(id);
	 		}
	 	Thread.sleep(5000);
	 	//to print discount% of the product[use travese xpath method]
	 	List<WebElement> discount = driver.findElements(By.xpath("(//h1[contains(text(),'Samsung Galaxy')]/../../../../../../../../../../../..//div[contains(text(),'%')])[3]"));
	 		for(WebElement FirstProductDiscount:discount) {
	 			System.out.println(FirstProductDiscount.getText());
	 		}
	 		Thread.sleep(6000);
	 		driver.quit();
	 		
	}

	}



