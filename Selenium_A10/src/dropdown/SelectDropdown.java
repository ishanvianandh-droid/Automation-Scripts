package dropdown;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropdown {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("file:///C:/Users/A.Ishanvi/OneDrive/Desktop/Dropdownn.html");
		
		//1--->Create an object of Select class
		WebElement dropdown1=driver.findElement(By.id("Country"));
		Select sel=new Select(dropdown1);
		//2--->Access The Methods
		sel.selectByIndex(3);
		Thread.sleep(3000);
		sel.selectByValue("5");
		Thread.sleep(3000);
		sel.selectByVisibleText("India");

	}

}
