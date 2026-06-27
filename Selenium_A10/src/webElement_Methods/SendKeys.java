package webElement_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SendKeys {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		//to search in search bar and click on Enter
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@class='nav-search-field ']/child::input")).sendKeys("bag",Keys.ENTER);

	}

}
