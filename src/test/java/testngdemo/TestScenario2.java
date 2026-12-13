package testngdemo;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestScenario2 
{
	@Test
	public void first_testcase() 
	{
		System.out.println("first Test Case - step1");
		Assert.assertEquals(true, true, "step1 passed"); //hard assertion, it stops here, it will pass.
		
		System.out.println("first Test Case - step2");
		
		SoftAssert sa = new SoftAssert();
		sa.assertEquals(false, true, "step2 failed");
		
		System.out.println("first Test Case - step3");
		sa.assertEquals(false, true, "step3 failed");
		
		System.out.println("first Test Case - step4");
		sa.assertEquals(false, true, "step4 failed");
		
		sa.assertAll();
				
	}
	
	@Test
	public void second_testcase() 
	{
		System.out.println("second Test case");
		
	}
	
	@Test
	public void third_case() 
	{
		System.out.println("third test Case");
		
	}
	
	@Test
	public void fourth_case() 
	{
		System.out.println("fourth Test Case");
		
	}
	
	@Test
	public void fifth_case() 
	{
		System.out.println("fifth Test Case");
		
	}
	
	@Test
	public void sixth_case() 
	{
		System.out.println("sixth Test Case");
		
	}

}
