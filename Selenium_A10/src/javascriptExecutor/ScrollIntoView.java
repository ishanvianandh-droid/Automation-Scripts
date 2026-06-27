package javascriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollIntoView {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.cricbuzz.com/");
		
	/*	//to perform ScrollintoView
		//1--> Inspect the WebElement
		WebElement ele = driver.findElement(By.xpath("//button[@title='More News']"));
		//2-->TYpecasting
		JavascriptExecutor js=(JavascriptExecutor)driver;
		//3-->call method
		js.executeScript("arguments[0].scrollIntoView(false)", ele);
		ele.click();*/
		
		//1-->inspect Webeleent and store in 1 reference variable
		WebElement ele = driver.findElement(By.xpath("//p[text()='India - Women']"));
		//2-->Typecasting
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true)", ele);
		ele.click();
		
		driver.quit();
	}

}