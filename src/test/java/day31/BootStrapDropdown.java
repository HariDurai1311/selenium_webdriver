package day31;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BootStrapDropdown {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
		
		driver.get("http://seleniumpractise.blogspot.com/2016/08/bootstrap-dropdown-example-for-selenium.html");
		driver.findElement(By.xpath("//button[contains(@class,'btn')]")).click();

		// Select a single option
		//driver.findElement(By.partialLinkText("HTML")).click();
		
		//Capture all the options and their size
		
		List<WebElement> options=driver.findElements(By.xpath("//button[@id='menu1']//span"));
		
		System.out.println("Number of Options in Dropodwn: " +options.size());
		
		//Enhanced For Loop
				for (WebElement dr:options) {
					System.out.println(dr.getText());
				}
	}

}
