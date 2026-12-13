package org.wipro.auto.saucedemo.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.wipro.auto.saucedemo.utilities.ReadPropertiesFile;

public class InitiateBrowser 
{
	public WebDriver driver;
	
	
	@BeforeMethod
	public void launchBrowser() throws Exception 
	{
		if(ReadPropertiesFile.config_properties("BrowserName").equalsIgnoreCase("Chrome"))
		{
			driver = new ChromeDriver();
			
		}
		
		else if (ReadPropertiesFile.config_properties("BrowserName").equalsIgnoreCase("Edge"))
		{
			driver = new EdgeDriver();
		}
		
		else if (ReadPropertiesFile.config_properties("BrowserName").equalsIgnoreCase("Safari"))
		{
			driver = new SafariDriver();
		}
		
		else
		{
			driver = new ChromeDriver();
		}
		
		driver.get(ReadPropertiesFile.config_properties("ApplicationURL"));
		driver.manage().window().maximize();
		
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(300));
		//Implicit Waits
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		
	}
	
	@AfterMethod
	public void closeBrowser() 
	{
		//driver.quit();
		
	}

}
