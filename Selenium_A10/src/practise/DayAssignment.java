package practise;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DayAssignment {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@placeholder='Search for products, brands and more']")).sendKeys("Wrogn men Watches",Keys.ENTER);
		Thread.sleep(2000);
		List<WebElement> price = driver.findElements(By.xpath("(//h3[text()='WROGN']/..//span[contains(text(),'Rs.')])"));
		for(WebElement prices:price) {
		System.out.println(prices.getText());

	}

}
}
