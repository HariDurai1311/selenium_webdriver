package day30;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HandleFrames {

	public static void main(String[] args) {
		
		ChromeOptions driver1=new ChromeOptions();
		driver1.addArguments("--incognito");
		
		WebDriver driver=new ChromeDriver(driver1);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
		
		driver.get("https://ui.vision/demo/webtest/frames/");
		
		//Frame 1
		
		WebElement frame1=driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
		driver.switchTo().frame(frame1);//Passed frame as a webelement//Switch to Frame1
		
		driver.findElement(By.xpath("//input[@name='mytext1']")).sendKeys("Hari");
		driver.switchTo().defaultContent();//go back to page
		
		//Frame 2
		WebElement frame2=driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
		driver.switchTo().frame(frame2);
		driver.findElement(By.xpath("//input[@name='mytext2']")).sendKeys("Durai");
		
		
		driver.switchTo().defaultContent();//go back to page
		
		//Frame3
		WebElement frame3=driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
		driver.switchTo().frame(frame3);
		driver.findElement(By.xpath("//input[@name='mytext3']")).sendKeys("QA");
		
		//Inner frame - Part of frame 3
		driver.switchTo().frame(0);//Switching based on index
		driver.findElement(By.xpath("//div[@class='AB7Lab Id5V1']")).click();
		driver.findElement(By.xpath("//div[@class='uHMk6b fsHoPb']")).click();
		
		driver.switchTo().defaultContent();
		
		//Frame 5
		WebElement frame5= driver.findElement(By.xpath("//frame[@src='frame_5.html']"));
		driver.switchTo().frame(frame5);
		driver.findElement(By.xpath("//input[@name='mytext5']")).sendKeys("Java Automation");
		
		//Inner frame - Part of frame 5
		driver.switchTo().frame(0);
		driver.findElement(By.partialLinkText("https://a9t9.com")).click();
		
		
		
	}

}
