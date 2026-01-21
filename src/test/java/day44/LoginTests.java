package day44;

import org.testng.annotations.Test;

public class LoginTests {
	
	@Test(priority=1, groups = {"sanity"})
	void loginbyemail()
	{
		System.out.println("loginbyemail");
	}
	
	@Test(priority=2, groups = {"sanity"})
	void loginbyfacebook()
	{
		System.out.println("loginbyfacebook");
	}
	
	@Test(priority=3, groups = {"sanity"})
	void loginbytwitter()
	{

		System.out.println("loginbytwitter");
	}

}
