package webElement_Methods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetText {

	public static void main(String[] args) throws InterruptedException  {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//click on Login Button
	    driver.get("https://www.facebook.com/");
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("(//div[@role='none'])[2]")).click();
	    Thread.sleep(2000);
	    //print HyperLink message
	    Thread.sleep(2000);
	    WebElement errmsg = driver.findElement(By.xpath("//span[contains(text(),'The email address')]"));
	    System.out.println(errmsg.getText());
	    String errmsg1 = driver.findElement(By.xpath("//span[contains(text(),'The email address')]")).getCssValue("color");
	    System.out.println(errmsg1);
	    String errms2 = driver.findElement(By.xpath("//span[contains(text(),'The email address')]")).getTagName();
        System.out.println(errms2);
        driver.quit();
	}

}
