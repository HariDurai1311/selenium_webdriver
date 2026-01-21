package day45;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderDemo {
	
	WebDriver driver;
	@BeforeClass
	void setup()
	{
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	@Test(dataProvider="login")
	void testLogin(String email, String pwd) throws InterruptedException
	{
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(email);
		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(pwd);
		driver.findElement(By.xpath("//input[@value='Login']")).click();
		Thread.sleep(2000);
		Boolean status=driver.findElement(By.linkText("My Account")).isDisplayed();
		if (status==true)
		{
			driver.findElement(By.linkText("Logout")).click();
			Assert.assertTrue(true);
		}
		else
		{
			Assert.fail();
		}}
		
	@AfterClass
		void tearDown()
		{
			driver.close();
		}
	
	 @DataProvider (name="login")
	  Object[][] loginData(){
	  Object data[][]= {
		  {"abc@gmail.com", "test123"},
		  {"haridurai1311@gmail.com", "Hari@1311"},
		  {"pavanol123@gmail.com", "test@123"},
		  {"abcd@gmail.com", "test34123"},
		  {"abc123@gmail.com", "testabcd123"},
		  
	  };
	  
	  return data;
	}
	 
	 //When user wants to pass specific data use indices
	 
	  @DataProvider (name="login1", indices= {0,1,2})
	  Object[][] loginData1(){
	  Object data[][]= {
		  {"abc@gmail.com", "test123"},
		  {"haridurai1311@gmail.com", "Hari@1311"},
		  {"pavanol123@gmail.com", "test@123"},
		  {"abcd@gmail.com", "test34123"},
		  {"abc123@gmail.com", "testabcd123"},
		  
	  };
	  
	  return data;
	}
}

