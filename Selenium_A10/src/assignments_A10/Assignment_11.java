package assignments_A10;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment_11 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demoapps.qspiders.com/ui/dropdown?sublist=0");
		//single select Dropdown
		WebElement Ccdropdown = driver.findElement(By.id("country_code"));
	    Select sel = new Select(Ccdropdown);
	    sel.selectByValue("+92");
	    
	    WebElement cdropdown = driver.findElement(By.id("select3"));
	    Select sel1= new Select(cdropdown);
	    sel1.selectByValue("India");
	    
	    WebElement sdropdown = driver.findElement(By.id("select5"));
	    Select sel3=new Select(sdropdown);
	    sel3.selectByIndex(14);
	    
	    
	    WebElement qdropdown = driver.findElement(By.id("select7"));
	    Select sel5=new Select(qdropdown);
	    sel5.selectByValue("2");
	    
	    driver.findElement(By.xpath("//a[text()='Multi Select']")).click();
	    
	    WebElement mselect = driver.findElement(By.xpath("//select[@id='select-multiple-native']"));
	    Select sel6=new Select(mselect);
	    sel6.selectByIndex(2);
	    sel6.selectByIndex(3);
	    boolean status = sel6.isMultiple();
	    System.out.println(status);
	    
	    driver.findElement(By.xpath("//button[text()='Add']")).click();
	    
	    driver.findElement(By.xpath("//a[text()='Disabled']")).click();
	    
	    WebElement cdropdown1 = driver.findElement(By.xpath("//select[@id='SelectCountry']"));
	    JavascriptExecutor js=(JavascriptExecutor)driver;
	    js.executeScript("arguments[0].removeAttribute('disabled')", cdropdown1);
	    Select sel7= new Select(cdropdown1);
	    sel7.selectByValue("India");
	    
	    WebElement stadropdown = driver.findElement(By.xpath("//select[@id='slectState']"));
	    JavascriptExecutor js1=(JavascriptExecutor)driver;
	    js1.executeScript("arguments[0].removeAttribute('disabled')", stadropdown);
	    Select sel8=new Select(stadropdown);
	    sel8.selectByIndex(2);
	    
	    
	    WebElement dropdown1 = driver.findElement(By.xpath("//select[@id='citySelect']"));
	    JavascriptExecutor js2=(JavascriptExecutor)driver;
	    js2.executeScript("arguments[0].removeAttribute('disabled')", dropdown1);
	    Select sel9=new Select(dropdown1);
	    sel9.selectByIndex(3);
	    
	    WebElement qdropdown1 = driver.findElement(By.xpath("//select[@id='select_quantity']"));
	    JavascriptExecutor js3=(JavascriptExecutor)driver;
	    js3.executeScript("arguments[0].removeAttribute('disabled')", qdropdown1);
	    Select sel10=new Select(qdropdown1);
	    sel10.selectByIndex(2);
	    
	    
	}
	

	}


