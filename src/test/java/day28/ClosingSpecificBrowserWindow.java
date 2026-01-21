package day28;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClosingSpecificBrowserWindow {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.manage().window().maximize();
	
		driver.navigate().to("https://opensource-demo.orangehrmlive.com/");
		driver.findElement(By.linkText("OrangeHRM, Inc")).click();
		
		Set<String> WindowIDs = driver.getWindowHandles();

		for (String ids:WindowIDs)//For Multiple windows
		{
			String title = driver.switchTo().window(ids).getTitle();
			System.out.println(title);
			
			/*if (title.equals("OrangeHRM") )//Single windows
			{
				driver.close();
				break;
			}*///Single windows
			if (title.equals("Human Resources Management Software | HRMS | OrangeHRM") || title.equals("Some other tiltle"))//Multiple windows
			{
				driver.close();
			
			}
	}}} 


