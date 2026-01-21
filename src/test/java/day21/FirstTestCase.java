package day21;

import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.edge.EdgeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.WebDriver;

public class FirstTestCase {

	public static void main(String[] args) {
		System.out.println("Testing is started");
		
		//1)Launch the browser
		//ChromeDriver driver=new ChromeDriver();
		WebDriver driver=new ChromeDriver(); //Upcasting (Child object Stored in Parent Variable)
		//WebDriver driver=new EdgeDriver();
		//WebDriver driver=new FirefoxDriver();
		
		//2) Open the URL
		driver.get("https://www.amazon.in/");
	
		
		//3) Validate the title
		String ActualTitle= driver.getTitle();
		System.out.println(ActualTitle);
		
		if(ActualTitle.equals("Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in"))
		{
			System.out.println("Testcase Passed");
		}
		else {
			System.out.println("Testcase  Failed");
		}
		
		if(ActualTitle.contains("Amazon"))
		{
			System.out.println("Testcase passed");
		}
		else {
			System.out.println("Testcase  Failed");
		}
		
		//4) Close the browser
		driver.close();
		
		//driver.quit();
		
		
	
	}}
 