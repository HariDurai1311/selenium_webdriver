package day43.pack;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertions {
	@Test
	
	void Test()
	{
		Assert.assertEquals(123, 123);//Pass
		//Assert.assertEquals("123", 123);//Fail
		//Assert.assertEquals("Hari", 123);//Fail
		Assert.assertEquals("Hari", "Hari");//Pass
		
		Assert.assertNotEquals("133", 123);//Pass
		//Assert.assertNotEquals("133", "133");//Fail
		
		Assert.assertTrue(true);//Pass
		//Assert.assertTrue(false);//Fail
		
		//Assert.assertFalse(true);//Fail
		Assert.assertFalse(false);//Pass
		
		//Assert.fail();//Fail
		
		

}}
