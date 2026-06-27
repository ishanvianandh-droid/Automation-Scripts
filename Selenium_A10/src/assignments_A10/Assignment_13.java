package assignments_A10;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Assignment_13 {


	public static void main(String[] args) throws IOException, InterruptedException {
		
      WebDriver driver=new ChromeDriver();
      driver.manage().window().maximize();
      //String time = LocalDateTime.now().toString().replace(":", "-");
      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
      //open the application
      driver.get("https://demo.automationtesting.in/Frames.html");
      //Enter Selenium in textBox
      //this is an iframe so switch to
        driver.switchTo().frame("singleframe");
        WebElement ele = driver.findElement(By.xpath("(//input[@type='text'])[1]"));
              ele.click();
    		  ele.sendKeys("Selenium");
    		  
       //take Screenshot of that WebElement
    		  File temp = ele.getScreenshotAs(OutputType.FILE);
    		  File permanent=new File("./screenshots/Selenium.png");
    		  FileHandler.copy(temp, permanent);
       //click on Iframe with an iframe
    		  driver.switchTo().defaultContent();
    		  Thread.sleep(2000);
      //switch two times for that frame
    		  //switch for Firstframe
    		  driver.findElement(By.linkText("Iframe with in an Iframe")).click();
    		  WebElement Firstframe = driver.findElement(By.xpath("//iframe[@src='MultipleFrames.html']"));
    		  driver.switchTo().frame(Firstframe);
    		  //switch to second Frame
    		   WebElement SecondFrame = driver.findElement(By.xpath("//iframe[@src='SingleFrame.html']"));
    		  driver.switchTo().frame(SecondFrame);
    		  //inspect the element
    		  WebElement ele1 = driver.findElement(By.xpath("(//h5[contains(text(),'iFrame Demo')]/..//input[@type='text'])"));
    		  ele1.click();
    		  ele1.sendKeys("Automation");
       //to take screenshot for text field
    		  File temp1 = ele1.getScreenshotAs(OutputType.FILE);
    		 File perm=new File("./screenshots/Automation.png");
    		  FileHandler.copy(temp1, perm);
     
	}

}
