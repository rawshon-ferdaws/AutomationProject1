package org.xyz.automation.abc;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.Test;

public class HandlingBrowser 
{
	@Test
	public void handleInprivateWindow() throws Exception 
	{
		/*
		ChromeOptions ops = new ChromeOptions();
		ops.addArguments("incognito");
		
		WebDriver driver = new ChromeDriver(ops); //launch the chrome browser
		*/
		
		//EdgeOptions ops = new EdgeOptions();
		//ops.addArguments("inprivate");
		
		WebDriver driver = new EdgeDriver(); //launch the edge browser
		//driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		driver.navigate().to("https://mail.rediff.com/cgi-bin/login.cgi");
		Thread.sleep(5000); //pause this for 5 sec
		
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//a[text()='Get a new Rediffmail ID']")).click();
		Thread.sleep(5000); //pause this for 5 sec
		
		driver.navigate().back(); //login page
		Thread.sleep(5000); //pause this for 5 sec
		
		driver.navigate().forward(); //registration page
		Thread.sleep(5000); //pause this for 5 sec
		
		driver.navigate().refresh(); //reload the page
		
		driver.navigate().to("https://mail.rediff.com/cgi-bin/login.cgi");
		
		
	}
		

}
