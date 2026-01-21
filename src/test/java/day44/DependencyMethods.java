package day44;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependencyMethods {
	

	@Test(priority=1)
	void openthepplication()
	{
		Assert.assertTrue(true);
		System.out.println("Open the application");
	}
	
	@Test(priority=2, dependsOnMethods = {"openthepplication"})
	void login()
	{
		Assert.assertTrue(true);
		System.out.println("Login into application");
	}
	
	@Test(priority=3, dependsOnMethods = {"login"})
	void search()
	{
		Assert.assertTrue(false);
		System.out.println("search");
	}
	
	@Test(priority=4, dependsOnMethods = {"login", "search"})
	void adv_search()
	{
		Assert.assertTrue(true);
		System.out.println("adv_search");
	}
	
	@Test(priority=5, dependsOnMethods = {"login"})
	void logout()
	{
		System.out.println("Logout from the application");
	}

}
