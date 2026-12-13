package org.xyz.automation.abc;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FirstAutomation 
{
	@Test
	public void validate_login_functionality() 
	{
		EdgeOptions ed_ops = new EdgeOptions();
		ed_ops.addArguments("inprivate");
		
		WebDriver driver = new EdgeDriver(); //launch the chrome browser
		driver.manage().window().maximize();
		
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(300));
		//Implicit Waits
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		
		//fetch the url
		String acturl = driver.getCurrentUrl(); 
		Assert.assertEquals(acturl, "https://mail.rediff.com/cgi-bin/login.cgi");
		
		//fetch the page title
		String actTitle = driver.getTitle();
		System.out.println(actTitle);
		
		Assert.assertEquals(actTitle, "Rediffmail - Free Email for Login with Secure Access");
		
		WebElement username_textbox = driver.findElement(By.id("login1"));
		username_textbox.sendKeys("testuser");
		username_textbox.clear();
		
		username_textbox.sendKeys("rawshon");
		
		driver.findElement(By.name("passwd")).sendKeys("pass123");
		
		
		
		WebElement checkbox_field = driver.findElement(By.cssSelector("[type='checkbox']"));
		System.out.println(checkbox_field.isSelected()); //true
		
		checkbox_field.click();
		System.out.println(checkbox_field.isSelected()); //false
		//driver.findElement(By.xpath("//button[text()='Log In']")).click();
		
	}

}
