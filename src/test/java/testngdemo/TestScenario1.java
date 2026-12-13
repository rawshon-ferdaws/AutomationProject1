package testngdemo;

import org.testng.annotations.Test;

public class TestScenario1 
{
	@Test(priority=1)
	public void first_testcase() 
	{
		System.out.println("first Test Case");
		
	}
	
	@Test(priority=2,groups="Smoke")
	public void second_testcase() 
	{
		System.out.println("second Test case");
		
	}
	
	@Test(groups="Regression")
	public void third_case() 
	{
		System.out.println("third test Case");
		
	}
	
	@Test(priority=0)
	public void fourth_case() 
	{
		System.out.println("fourth Test Case");
		
	}
	
	@Test(priority=-1,groups="Sanity")
	public void fifth_case() 
	{
		System.out.println("fifth Test Case");
		
	}
	
	@Test(priority=-2)
	public void sixth_case() 
	{
		System.out.println("sixth Test Case");
		
	}

}
