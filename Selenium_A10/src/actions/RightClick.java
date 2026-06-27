package actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClick {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		//1--->create object of actions class
		Actions act=new Actions(driver);
		//to right click on webpage
		act.contextClick().perform();
		//to inspect the WebElement
		WebElement ele = driver.findElement(By.xpath("//*[.='right click me']"));
		act.contextClick(ele).perform();
		driver.quit();

	}

}
