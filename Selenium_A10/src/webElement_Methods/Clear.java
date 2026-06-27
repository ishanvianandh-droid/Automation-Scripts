package webElement_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Clear {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.vtiger.com/vtigercrm/");
		WebElement ele = driver.findElement(By.id("username"));
		ele.clear();
		ele.sendKeys("Ishaa");
		WebElement pwd = driver.findElement(By.id("password"));
        pwd.clear();
        pwd.sendKeys("Ishg@123");
        driver.findElement(By.xpath("//button[text()='Sign in']")).click();
        driver.quit();
	}

}
