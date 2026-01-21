package day43.pack;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionDemo {
	
	@Test
	void testTitle()

	{
		String exp_title="OpenCart";
		String act_title="OpenCart";
		
		/*if (exp_result.equals(act_result))
		{
			System.out.println("Testcase is passed");
		}
		
		else
		{
			System.out.println("Testcase is failed");
		}*/
		
		//Assert.assertEquals(exp_title, act_title);
		
		if (exp_title.equals(act_title))
		{
			System.out.println("Testcase is passed");
			Assert.assertTrue(true);
		}
		
		else
		{
			System.out.println("Testcase is failed");
			Assert.assertTrue(false);
		}
	}
}
