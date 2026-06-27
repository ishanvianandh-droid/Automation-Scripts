package javascriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Disable_textField {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//to open an application
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		//to click on disabled
		driver.findElement(By.xpath("//li[text()='Disabled']")).click();
		//To handle Disabled Elements
		//1--->inspect the webelement
		WebElement ele = driver.findElement(By.id("name"));
		//2--->Typecasting
		JavascriptExecutor js=(JavascriptExecutor)driver;
	    //3--->Call method [removeAttribute]
		js.executeScript("arguments[0].removeAttribute('disabled')", ele);
		Thread.sleep(2000);
		//4--->Perform specific operation on webelement
		js.executeScript("arguments[0].value='ishanvi'", ele);
		js.executeScript("history.go()");
		Thread.sleep(3000);
		driver.quit();

	}

}
