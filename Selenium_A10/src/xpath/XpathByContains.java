package xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByContains {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		String text = driver.findElement(By.xpath("//div[contains(text(),'Demo')]")).getText();
		System.out.println(text);
		Thread.sleep(5000);
		driver.quit();

	}

}
