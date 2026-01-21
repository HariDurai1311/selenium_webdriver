package day43.pack;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class c1 {
	
	@BeforeTest
	void Login()
	{
		System.out.println("BeforeTest");
	}
	@AfterTest
	void Logout()
	{
		System.out.println("AfterTest");
	}
	@Test(priority=-100)
	void Search()
	{
		System.out.println("Test1");
	}

}
