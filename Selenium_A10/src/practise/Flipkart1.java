package practise;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flipkart1 {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/");
		driver.findElement(By.xpath("//input[contains(@class,'desktop-searchBar')]")).sendKeys("Zouk Bags",Keys.ENTER);
		List<WebElement> names = driver.findElements(By.xpath("//h4[@class='product-product']"));
		for(WebElement phnames:names) {
			System.out.println(phnames.getText());
		}
		List<WebElement> prices = driver.findElements(By.xpath("//span[contains(@class,'product-discountedPrice')]"));
		for(WebElement bagprice:prices) {
		System.out.println(bagprice.getText());
		System.out.println(bagprice.getSize());
		//driver.quit();

	}
	}
}

