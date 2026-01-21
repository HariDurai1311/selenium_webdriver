package day43;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

/* 1)Login
 * 2Search
 * 3)Advanced Search
 * 4)Logout */
public class AnnotationsDemo1 {
	
	@BeforeClass
	void Login()
	{
		System.out.println("This is login");
	}
	@AfterClass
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
