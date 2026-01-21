package day32;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutosuggestDropdown {
	
	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.manage().window().maximize();
	
		driver.get("https://www.google.com/?safe=active&ssui=on");
		
		driver.findElement(By.xpath("//div[@class = 'niO4u VDgVie SlP8xc']")).click();

		driver.findElement(By.name("q")).sendKeys("Selenium");
		List<WebElement> lists = driver.findElements(By.xpath("//ul[@role='listbox']//li[@role='presentation']"));
		
		System.out.println(lists.size());
		
		//driver.findElement(By.xpath("//div[@class = 'niO4u VDgVie SlP8xc']")).click();
		
		//Normal For Loop
		for (int i=0; i<lists.size(); i++)
		{
			System.out.println(lists.get(i).getText());
			
			if (lists.get(i).getText().equals("selenium"))
			{
				lists.get(i).click();
				break;
			}
			
		
		
}
		driver.findElement(By.xpath("//div[@role='presentation']")).click();}}
