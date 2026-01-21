package day28;

import java.time.Duration;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlesbrowserWindows {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.manage().window().maximize();
	
		driver.navigate().to("https://opensource-demo.orangehrmlive.com/");
		driver.findElement(By.linkText("OrangeHRM, Inc")).click();
		
		Set<String> WindowIDs = driver.getWindowHandles();
		System.out.println(WindowIDs);
		
		//Approach 1 - //For Only 2 windows
		/*List<String> WindowsList= new ArrayList<String>(WindowIDs);
		String ParentID = WindowsList.get(0);
		System.out.println("Parent ID is:" +ParentID);
		String ChildID = WindowsList.get(1);
		System.out.println("Child ID is:" +ChildID);
		
		 //Switch to Child Window
		driver.switchTo().window(ChildID);
		System.out.println(driver.getTitle());
		
		//Switch to Parent Window
		driver.switchTo().window(ParentID);
		System.out.println(driver.getTitle());*/
		
		
		//Approach 2
		for (String ids:WindowIDs)//For Multiple windows
		{
			String title = driver.switchTo().window(ids).getTitle();
			
			if (title.equals("OrangeHRM"))
			{
				System.out.println(driver.getCurrentUrl());
				
				//Some validation on the Parent window
			}
			else
			{
				System.out.println(driver.getCurrentUrl());	
			}
		}

	}

}
