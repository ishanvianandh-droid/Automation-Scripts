package practise;

import java.time.Duration;

//import javax.swing.text.Document;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Iframe1 {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://practice-automation.com/iframes/");
		//to switch from main page to iframe
		driver.switchTo().frame("top-iframe");
		//to scroll till the end
		//1---> inspect Webelement
		WebElement element = driver.findElement(By.linkText("Get started"));
		//2--->typescript
		JavascriptExecutor js=(JavascriptExecutor) driver;
		//3--->use executescript method
		js.executeScript("arguments[0].scrollIntoView(true)",element);
		//4-->perform operations on it
		//element.click();
		js.executeScript("arguments[0].click()",element);
		//to come out of the frame 
		//scroll till bottom of page
		driver.switchTo().defaultContent();
		//js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
		//switch to selenium iframe and scroll till bottom
		WebElement selenium = driver.findElement(By.xpath("//iframe[@title='Selenium']"));
		driver.switchTo().frame(selenium);
		js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
		//1-->inspect the element
		WebElement search = driver.findElement(By.className("DocSearch-Button-Placeholder"));
		search.click();
		search.sendKeys("tools");
		js.executeScript("arguments[0].value='tools'",search);
		

	}

}
