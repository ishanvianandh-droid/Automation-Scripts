package assignments_A10;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_12 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demoapps.qspiders.com/ui/checkbox/disabled?sublist=2");
		//to click on diasbled
		//1--->inspect the webelement
		WebElement ele = driver.findElement(By.id("domain_a"));
		//2--->Typecasting
		JavascriptExecutor js=(JavascriptExecutor)driver;
		//3--->Call method [removeAttribute]
		js.executeScript("arguments[0].removeAttribute('disabled')", ele);
		ele.click();
		WebElement ele1 = driver.findElement(By.xpath("//input[@id='mode_ab']"));
		js.executeScript("arguments[0].removeAttribute('disabled')", ele1);
		ele1.click();
		WebElement ele2=driver.findElement(By.id("asb"));
		js.executeScript("arguments[0].removeAttribute('disabled')", ele2);
		ele2.click();
		WebElement ele3=driver.findElement(By.id("subm"));
		ele3.click();

	}

}
