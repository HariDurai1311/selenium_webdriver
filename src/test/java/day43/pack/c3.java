package day43.pack;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class c3 {
	@BeforeSuite
	void Login()
	{
		System.out.println("BeforeSuite");
	}
	@AfterSuite
	void Logout()
	{
		System.out.println("AfterSuite");
	}
}
