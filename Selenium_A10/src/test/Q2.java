package test;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Q2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		Thread.sleep(5000);
		List<WebElement> ele = driver.findElements(By.tagName("a"));
		//To print count all the links on web page
		System.out.println(ele.size());
		//to print names of all links on web page
		for(WebElement links:ele) {
			String names = links.getText();
			System.out.println(names);
		}

	}

}
