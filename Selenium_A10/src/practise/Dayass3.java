package practise;

import java.util.List;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Dayass3 {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.cricbuzz.com/");
		driver.findElement(By.partialLinkText("Points Table")).click();
		//1----> inspect the Webpage
		Thread.sleep(3000);
		TakesScreenshot ts=(TakesScreenshot)driver;
		//WebElement Flag = driver.findElement(By.xpath("(//img[@alt='flag-img'])[1]"));
		//2--->call the method
		File temp = ts.getScreenshotAs(OutputType.FILE);
		//3-->Create file object and store in permanent location
		File perm=new File("./screenshots/cricbuzz.png");
		FileHandler.copy(temp, perm);
         //To print or getetxt of RCB points using Axis
		WebElement point = driver.findElement(By.xpath("(//span[text()='RCB']/following::div)[5]"));
		System.out.println(point.getText());
		System.out.println("--------------");
		
		//to get team name using axis
		WebElement point1 = driver.findElement(By.xpath("(//div[@class='flex items-center justify-start w-full gap-2']/descendant::span)[1]"));
        System.out.println(point1.getText());
        System.out.println("--------------------------------------------");
        
        //to get TeamNames using xpath by axis and for loop for fetching the values
        List<WebElement> teamNames = driver.findElements(By.xpath("//div[@class='flex items-center justify-start w-full gap-2']/descendant::span[@class='text-gray-600']"));
	     for(WebElement names:teamNames) {
	    	 System.out.println(names.getText());
	     }
	     
	     //to get all the links in the webpage using Tagname method
	     List<WebElement> links = driver.findElements(By.tagName("a"));
	     System.out.println("-------------------");
	     //to count the number of links using size() method
	     System.out.println(links.size());
	     for(WebElement alllinks:links) {
	    	 //to get name of links
	    	 System.out.println(alllinks.getText());
	    	 //to get the url of link attribute
	    	System.out.println(alllinks.getAttribute("href"));
	     }
	     //to fetch all the images in webpage using Tagname method
	     List<WebElement> img = driver.findElements(By.tagName("img"));
	     System.out.println("-----------------------");
	     //to count the number of images using size method
	     System.out.println(img.size());
	     for(WebElement allimg:img) {
	    	 //to get name of images
	    	 System.out.println(allimg.getText());
	    	 //to get the source of image attribute
	    	System.out.println(allimg.getAttribute("src"));
	     }
	     Thread.sleep(4000);
	     driver.quit();
	}

}
