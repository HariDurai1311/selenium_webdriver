package day42;

import org.testng.annotations.Test;

public class FirstTestCase {
	
	
	@Test(priority=1)
	void openthepplication()
	{
		System.out.println("Open the application");
	}
	
	@Test(priority=2)
	void login()
	{
		System.out.println("Login into application");
	}
	
	@Test(priority=3)
	void logout()
	{
		System.out.println("Logout from the application");
	}

}
