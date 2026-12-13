package org.xyz.automation.abc;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class SauceDemo 
{
	@Test
	public void automate_login_functionality_saucedemo() 
	{
		WebDriver driver = new ChromeDriver(); //launch the chrome browser
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		
		WebElement username_textbox = driver.findElement(By.id("user-name"));
		username_textbox.sendKeys("standard_user");
		
		
		driver.findElement(By.name("password")).sendKeys("secret_sauce");
		driver.findElement(By.cssSelector("input[value='Login']")).click();
		
	
		
	}

}
