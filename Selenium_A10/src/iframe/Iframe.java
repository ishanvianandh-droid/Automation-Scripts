package iframe;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Iframe {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.rediff.com/");
		driver.switchTo().frame("moneyiframe");
		WebElement ele = driver.findElement(By.xpath("(//span[@class='sensex'])[1]"));
		ele.click();
		driver.switchTo().defaultContent();
		driver.findElement(By.linkText("Sign in")).click();
		
		

	}

}
