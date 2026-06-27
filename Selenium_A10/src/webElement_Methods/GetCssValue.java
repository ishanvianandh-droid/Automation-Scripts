package webElement_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetCssValue {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		String property = driver.findElement(By.xpath("//span[text()='Log in']")).getCssValue("color");
		System.out.println(property);
		Thread.sleep(5000);
		driver.quit();

	}

}
