package dropdown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class CaptureAllOptions {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demoapps.qspiders.com/ui/dropdown?sublist=0");
		//driver.get("file:///C:/Users/A.Ishanvi/OneDrive/Desktop/Dropdownn.html");
		WebElement dropdown1=driver.findElement(By.id("select3"));
		//WebElement dropdown1=driver.findElement(By.id("Country"));
		Select sel=new Select(dropdown1);
		List<WebElement> alloptions = sel.getOptions();
		
		for(WebElement ele:alloptions) {
			System.out.println(ele.getText());
		}

	}

}
