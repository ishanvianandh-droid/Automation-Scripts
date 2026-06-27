package assignments_A10;

import java.util.List;

//import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_7 {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		//Open The Application
		driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.abhibus.com/");
		String OPtionToSelect = "Hyderabad";
		driver.findElement(By.xpath("//input[@placeholder='Leaving From']")).sendKeys("Hyderabad");
		List<WebElement> optionList = driver.findElements(By.xpath("(//input[@placeholder='Leaving From'])"));
		for(WebElement ele:optionList) {
			String currentOptionList = ele.getText();
			if(currentOptionList.contains(OPtionToSelect)) {
				ele.click();
				break;
			}
		}
	}

}









/*//click on dropdown
		driver.findElement(By.xpath("(//div[contains(@class,'input-prefix col auto')])[1]")).click();
		//Select Single OPtion
		driver.findElement(By.xpath("//input[@placeholder=\"Leaving From\"]")).click();*/
