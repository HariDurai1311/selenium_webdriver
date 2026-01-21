package day31;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropdown {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		WebElement dropdown= driver.findElement(By.xpath("//select[@id='country']"));
		Select ind= new Select(dropdown);
		
		//Select By Visible text
		ind.selectByVisibleText("Japan");
		
		//Select By index
		ind.selectByIndex(1);
		
		//Select by value
		ind.selectByValue("uk");
		
		//Capture all the options from dropdown
		List<WebElement> options=ind.getOptions();
		System.out.println("Number of Options in Dropodwn: " +options.size());
		
		//Printing all the options
		//Normal For Loop
		for (int i=0;i<options.size();i++) {
			System.out.println(options.get(i).getText());
			
		}
		
		//Enhanced For Loop
		for (WebElement dr:options) {
			System.out.println(dr.getText());
		}
		
		//System.out.println(options

	}

}
