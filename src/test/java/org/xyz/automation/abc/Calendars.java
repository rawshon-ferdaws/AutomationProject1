package org.xyz.automation.abc;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Calendars 
{
	@Test(enabled=false)
	public void calendar_textbox() 
	{
		WebDriver driver = new EdgeDriver(); //launch the chrome browser
		driver.get("https://practice-automation.com/calendars/");
		
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[contains(@name,'selectorenteradate')]")).sendKeys("2000-02-04");
		driver.findElement(By.xpath("//button[contains(@aria-label,'Fri Feb 04 2000')]")).click();
		
		
	}
	
	@Test
	public void calendar_icon() 
	{
		WebDriver driver = new EdgeDriver(); //launch the chrome browser
		
		driver.get("https://www.agoda.com/");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.cssSelector("[data-selenium='checkInText']")).click();
		driver.findElement(By.cssSelector("[data-selenium-date='2026-12-02']")).click();
		driver.findElement(By.cssSelector("[data-selenium-date='2026-12-04']")).click();
		
		
	}

}
