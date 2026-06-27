package xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathUsingAxes {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/A.Ishanvi/OneDrive/Desktop/Table.html");
		WebElement heading = driver.findElement(By.xpath("//th[text()='IMDB Rating']"));
		System.out.println(heading.getText());
		WebElement imdb1 = driver.findElement(By.xpath("//table/tbody/tr[2]/td[count(//table/tbody/tr/th[text()='IMDB Rating']/preceding-sibling::th)+1]"));
        System.out.println(imdb1.getText());
        WebElement imdb2 = driver.findElement(By.xpath("//table/tbody/tr[3]/td[count(//table/tbody/tr/th[text()='IMDB Rating']/preceding-sibling::th)+1]"));
        System.out.println(imdb2.getText());
        WebElement imdb3 = driver.findElement(By.xpath("//table/tbody/tr[4]/td[count(//table/tbody/tr/th[text()='IMDB Rating']/preceding-sibling::th)+1]"));
        System.out.println(imdb3.getText());
        //driver.quit();
        WebElement imdb = driver.findElement(By.xpath("//td[text()='Dhurandhar']//following-sibling::td"));
        System.out.println(imdb.getText());
	}

}
