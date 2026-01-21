package day22;

import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LocatorsDemo {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/login.html");
		driver.manage().window().maximize();
		
		//name		
		driver.findElement(By.name("passwd")).sendKeys("Hari1311");
		
		//id
		driver.findElement(By.id("email")).sendKeys("Mac@gmail.com");
		//Boolean boo= driver.findElement(By.id("topcartlink")).isDisplayed();
		//System.out.println(boo);
		
		//Link text and Partial Link Text
		//driver.findElement(By.linkText("Register")).click();
		//driver.findElement(By.partialLinkText("Return")).click();
		
		//ClassName
		List<WebElement> Links=driver.findElements(By.className("dropdown"));
		System.out.println("Size of Links:" +Links.size());
		
		//TagName
		List<WebElement> Links1=driver.findElements(By.tagName("a"));
		System.out.println("Size of Links:" +Links1.size());
		
		List<WebElement> Links2=driver.findElements(By.tagName("img"));
		System.out.println("Number of Image:" +Links2.size());
		
		
		
		

	}
 
}
