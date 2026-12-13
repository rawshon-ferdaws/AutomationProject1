package testngdemo;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestScenario5 
{
	@Test
	public void first_testcase() 
	{
		System.out.println("first Test Case");
		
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
	public void fifth_testcase() 
	{
		System.out.println("fifth Test Case");
		Assert.assertEquals("FIRST TC", "FIRST"); //failed
		
		
	}
	
	@Test
	public void sixth_testcase() 
	{
		System.out.println("sixth Test Case");
		
	}

}
