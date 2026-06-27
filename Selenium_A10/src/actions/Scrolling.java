package actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Scrolling {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.cricbuzz.com/");
		Actions act=new Actions(driver);
		//act.scrollByAmount(0, 2000).perform();
		//1-->inspect webelement
		WebElement ele = driver.findElement(By.xpath("//button[@title='More Photos']"));
		act.scrollToElement(ele).perform();

	}

}
