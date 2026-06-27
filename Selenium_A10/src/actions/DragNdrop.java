package actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragNdrop {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demo.automationtesting.in/Static.html");
		//create the object of actions class
		Actions act=new Actions(driver);
		//find element by inspecting for dragging 
		WebElement source = driver.findElement(By.id("angular"));
		//find element by dropping
		WebElement target = driver.findElement(By.id("droparea"));
		//act.dragAndDrop(source, target).perform();
		
		//to do Drag and drop without using drag and drop method
		act.clickAndHold(source).moveToElement(target).release().perform();
		

	}

}
