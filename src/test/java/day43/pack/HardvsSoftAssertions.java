package day43.pack;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardvsSoftAssertions {
	@Test
	
	void Test_HardAssert()
	{
		System.out.println("Testing");
		System.out.println("Testing");
		
		Assert.assertEquals(1, 1);
		System.out.println("Testing");
		System.out.println("Testing");
		
		

}
	
	void Test_SoftAssert()
	{
		System.out.println("Testing");
		System.out.println("Testing");
		
		SoftAssert sa=new SoftAssert();
		sa.assertEquals(1, 2);
	
		System.out.println("Testing");
		System.out.println("Testing");
		sa.assertAll();
		
		

}
}
