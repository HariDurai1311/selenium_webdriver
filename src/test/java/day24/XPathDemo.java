package day24;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPathDemo {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		//XPath with Single Attribute
		driver.findElement(By.xpath("//input[@id='small-searchterms']")).sendKeys("T-Shirt");
		
		//XPath with Multiple Attribute
		driver.findElement(By.xpath("//button[@type='submit'][@class='button-1 search-box-button']")).click();
		
		//XPath with And Operator 
		driver.findElement(By.xpath("//input [@type='checkbox' and @name='advs']")).click();
		
		//XPath with OR Operator 
		driver.findElement(By.xpath("//button[@type='button' or @class='button-1']")).click();

		//XPath with inner text
		driver.findElement(By.xpath("//a[text()='View all']")).click();
		
		Boolean boo=driver.findElement(By.xpath("//*[text()='Apple']")).isDisplayed();
		System.out.println("Status of Apple  Displayed :" +boo);
		
		String S= driver.findElement(By.xpath("//*[text()='Apple']")).getText();
		System.out.println(S);
		
		String S1= driver.findElement(By.xpath("//*[text()='Information']")).getText();
		System.out.println(S1);
		
		//XPath with contains
		driver.findElement(By.xpath("//img[contains(@title,'Show products')]")).click();
		
		//XPath with Starts-with  
		driver.findElement(By.xpath("//input[starts-with(@type,'chec')]")).click();
		
		//Chained XPath
		driver.findElement(By.xpath("//li[@class='item']/input")).click();
		Boolean boo1 = driver.findElement(By.xpath("//li[@class='item']/input")).isSelected();
		System.out.println("Checked box Ennabled:" +boo1);
	}
    
}
