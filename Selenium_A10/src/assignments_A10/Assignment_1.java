package assignments_A10;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_1 {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		
		//Launch retypes application in maximize mode
		driver.manage().window().maximize();
		driver.get("https://www.redbus.in/");
		
		//to verify whether welcome page is displayed or not
		 String url = driver.getCurrentUrl();
		 System.out.println(url);
		 if(url.equals("https://www.redbus.in/")) {
			 System.out.println("redbus page is displayed");
		 }else {
			 System.out.println("redbus page is not displayed");
		 }
		 
		 //to capture Source code of application
		 String source = driver.getPageSource();
		 System.out.println(source);
		 
		 //to capture height and width of application
		 Dimension size = driver.manage().window().getSize();
			System.out.println("height:"+size.getHeight());
			System.out.println("Width:"+size.getWidth());
			
		//to capture position of application
			Point position = driver.manage().window().getPosition();
			System.out.println(position.getX());
			System.out.println(position.getY());
			
		//Close the application
			driver.quit();
		
	}

}

