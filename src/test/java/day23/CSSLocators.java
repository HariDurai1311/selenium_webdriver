package day23;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSLocators {

	public static void main(String[] args) {
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/");
		
		driver.manage().window().maximize();
		
		//Tagname#ID
		//driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("T-Shirt");
		//#ID
		//driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("T-Shirt");
		
		//Tagname.ClassName
		//driver.findElement(By.cssSelector("input.search-box-text")).sendKeys("And T-Shirt");
		//.ClassName
		//driver.findElement(By.cssSelector(".search-box-text")).sendKeys("And T-Shirt");
		
		//Tagname[Attribute="Value"]
		//driver.findElement(By.cssSelector("input[placeholder='Enter your email here...']")).sendKeys("hari@gmail.com");
		
		//[Attribute="Value"]
		//driver.findElement(By.cssSelector("input[placeholder='Enter your email here...']")).sendKeys("hari1311@gmail.com");
		
		//Tagname.classname[Attribute="Value"]
		driver.findElement(By.cssSelector("input.search-box-text[name='q']")).sendKeys("hari1311@gmail.com");
		
		//Tagname.classname[Attribute="Value"]
		driver.findElement(By.cssSelector(".search-box-text[name='q']")).sendKeys("hari1311@gmail.com");
				

	}

}
