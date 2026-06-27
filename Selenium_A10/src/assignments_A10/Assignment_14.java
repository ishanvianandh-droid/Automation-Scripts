package assignments_A10;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Assignment_14 {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.globalsqa.com/demo-site/draganddrop/");
		//create an object of actions class
		Actions act=new Actions(driver);
		WebElement iframe=driver.findElement(By.xpath("(//iframe[@class='demo-frame'])[1]"));
		driver.switchTo().frame(iframe);
		//inspect source element
		WebElement source = driver.findElement(By.xpath("//img[@alt='Planning the ascent']"));
		//inspect target element
		WebElement target = driver.findElement(By.xpath("//div[contains(@class,'ui-widget-content ui-state-')]"));
		act.dragAndDrop(source, target).perform();

	}

}
