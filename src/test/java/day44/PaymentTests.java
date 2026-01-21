package day44;

import org.testng.annotations.Test;

public class PaymentTests {
	
	@Test(priority=1, groups = {"sanity", "regression", "functional"})
	void PaymentinRupees()
	{
		System.out.println("PaymentinRupees");
	}
	
	@Test(priority=2, groups = {"sanity", "regression", "functional"})
	void PaymentinDollar()
	{
		System.out.println("PaymentinDollar");
	}
	
	@Test(priority=3, groups = {"sanity", "regression", "functional"})
	void PaymentinEuro()
	{

		System.out.println("PaymentinEuro");
	}

}
