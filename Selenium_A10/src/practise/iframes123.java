package practise;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class iframes123 {

	public static void main(String[] args) throws IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		String time = LocalDateTime.now().toString().replace(":", "-");
		driver.get("https://selectorshub.com/iframe-scenario/");
		//switch to outerframe
		driver.switchTo().defaultContent();
		WebElement outerf = driver.findElement(By.xpath("(//iframe[contains(@id,'pact')])[1]"));
		driver.switchTo().frame(outerf);
		//switch to middleFrame
		WebElement middlef = driver.findElement(By.xpath("(//iframe[@src='https://selectorshub.com/input-box/'])[1]"));
		driver.switchTo().frame(middlef);
		//switch to innermost frame
		WebElement innerf = driver.findElement(By.xpath("(//iframe[@src='https://selectorshub.com/input-box-copy/'])[1]"));
		driver.switchTo().frame(innerf);
		//1-->inspect the WebElement
		WebElement textField = driver.findElement(By.id("glaf"));
				textField.click();
				textField.sendKeys("innermost iframe");
		//2-->call the method
		     File temploc=textField.getScreenshotAs(OutputType.FILE);
		//3-->create permanent file
		     File permloc=new File("./screenshots/innerframe.png");
		     FileHandler.copy(temploc, permloc);
		//Switch to MiddleFrame
		     driver.switchTo().parentFrame();
		     //1-->inspect that element
		     WebElement textfield1 = driver.findElement(By.id("jex"));
		     textfield1.sendKeys("dev");
		     //2-->create temp loc
		     File temploc1 = textfield1.getScreenshotAs(OutputType.FILE);
		     //3--create Permloc
		     File permloc1=new File("./screenshots"+time+".png");
		     FileHandler.copy(temploc1, permloc1);
		 //Switch to Outer most frame
		     driver.switchTo().defaultContent();
		     driver.switchTo().frame(outerf);
		     WebElement linker = driver.findElement(By.partialLinkText("Get Free Access"));
		     JavascriptExecutor js=(JavascriptExecutor)driver;
		     js.executeScript("arguments[0].click()",linker);
		     Set<String> ele = driver.getWindowHandles();
		     for(String id:ele) {
		     driver.switchTo().window(id);
		     }
		     //Screenshot of Webpage
		     //1--->typecasting
		     TakesScreenshot ts=(TakesScreenshot)driver;
		     //2-->create temp
		     File temp = ts.getScreenshotAs(OutputType.FILE);
		     //3-->create perm
		     File perm=new File("./screenshots/Webpage.png");
		     FileHandler.copy(temp, perm);
		     Set<String> ids = driver.getWindowHandles();
		     for(String allids:ids) {
		    	 driver.switchTo().window(allids);
		     }
		    /* WebElement links = driver.findElement(By.tagName("a"));
		     for(WebElement alllinks:links) {
		    	 System.out.println(alllinks.getText());
		    	 System.out.println(alllinks.getAttribute("href"));
		     }*/
		     
		    driver.findElement(By.xpath("//span[text()='Claim It Here']")).click();
		     
		     
		     
		

	}

}
