package day44;

import org.testng.annotations.Test;

public class SignupTests {
	
	@Test(priority=1, groups = {"regression"})
	void Signupbyemail()
	{
		System.out.println("Signupbyemail");
	}
	
	@Test(priority=2, groups = {"regression"})
	void Signupfacebook()
	{
		System.out.println("Signupfacebook");
	}
	
	@Test(priority=3, groups = {"regression"})
	void Signuptwitter()
	{

		System.out.println("Signuptwitter");
	}

}
