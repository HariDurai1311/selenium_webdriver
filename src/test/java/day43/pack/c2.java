package day43.pack;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class c2 {
	@Test(priority=-100)
	void Search1()
	{
		System.out.println("Test2");
	}
	@Test(priority=-100)

	
	@BeforeMethod
	void BeforeMethod()
	{
		System.out.println("BeforeMethod");
	}
	
	@AfterMethod
	void AfterMethod()
	{
		System.out.println("AfterMethod");
	}
	
	@BeforeClass
	void BeforeClass()
	{
		System.out.println("BeforeClass");
	}
	
	@AfterMethod
	void AfterClass()
	{
		System.out.println("AfterClass");
	}


}
