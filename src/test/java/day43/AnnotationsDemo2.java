package day43;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/* 1)Login
 * 2)Search
 * 3)Logout
 * 4)Login
 * 5)Advanced Search
 * 6)Logout */
public class AnnotationsDemo2 {
	
	@BeforeMethod
	void Login()
	{
		System.out.println("This is login");
	}
	@AfterMethod
	void Logout()
	{
		System.out.println("This is logout");
	}
	@Test(priority=-100)
	void Search()
	{
		System.out.println("This is Search");
	}
    @Test(priority=1)
	void AdvancedSearch()
	{
		System.out.println("This is AdvancedSearch");
	}

}
