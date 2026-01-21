package day21;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SecondTestCase {

	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demo.nopcommerce.com/");
		
		String Actual_Title= driver.getTitle();
		System.out.println(Actual_Title);
		
		if (Actual_Title.equalsIgnoreCase("nopCommerce demo Store"))
		{
			System.out.println("Testcase Passed");
		}
		else {
			System.out.println("Testcase Failed");
		}
		
		Thread.sleep(5000);
		
		driver.quit();
	}

}
