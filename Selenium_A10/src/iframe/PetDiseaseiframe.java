package iframe;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PetDiseaseiframe {

	public static void main(String[] args)  {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://petdiseasealerts.org/");
		
		//1-->inspect that web element to be scolled and clicked
		WebElement ele = driver.findElement(By.linkText("Go to maps"));
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true)",ele);
		ele.click();
		//to click on maps
		WebElement frame = driver.findElement(By.xpath("//iframe[contains(@id,'map-instance-')]"));
		driver.switchTo().frame(frame);
		driver.findElement(By.id("montana")).click();
		

	}

}
