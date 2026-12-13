package org.xyz.automation.abc;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class KeyboardMouseWindowsAlertsFarames 
{
	@Test
	public void handleFrames() throws Exception 
	{
		WebDriver driver = new EdgeDriver(); //launch the edge browser
		driver.manage().window().maximize();
		
		driver.get("https://demoqa.com/frames");
		
		//Main Page
		System.out.println(driver.findElement(By.xpath("//h1[text()='Frames']")).getText());
		driver.switchTo().frame("frame1");
		System.out.println(driver.findElement(By.xpath("//h1[text()='This is a sample page']")).getText());
		
		//Return to Main page
		driver.switchTo().defaultContent();
		System.out.println(driver.findElement(By.xpath("//h1[text()='Frames']")).getText());
		CaptureScreenshot.testresult(driver, "handleFrames");
	}
	
	
	@Test
	public void handleAlerts() throws Exception 
	{
		WebDriver driver = new EdgeDriver(); //launch the edge browser
		driver.manage().window().maximize();
		
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		driver.findElement(By.xpath("//button[text()='Log In']")).click();
		
		//Alerts
		//driver.switchTo().alert().sendKeys("test");
		driver.switchTo().alert().accept();
		CaptureScreenshot.testresult(driver, "handleAlerts");
	}
	
	
	public void handleMouse() 
	{
		WebDriver driver = new EdgeDriver(); //launch the edge browser
		driver.manage().window().maximize();
		
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		
		//Implicit Waits
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		Actions act = new Actions(driver);
		//Mouse Hover
		act.moveToElement(driver.findElement(By.xpath("//button[text()='Payments']"))).perform();
		act.click(driver.findElement(By.xpath("//a[text()='Mobile Recharge']"))).perform();
		//act.scrollToElement(driver.findElement(By.xpath("//a[text()='Privacy Policy']"))).perform();
		
		//Handle Multiple Windows
		Set<String> windowsid = driver.getWindowHandles();
		//[w1, w2, w3,...] this list will be unique but not in sequence
		System.out.println(windowsid);
		
		Iterator<String> itr = windowsid.iterator();
		String win1 = itr.next();
		String win2 = itr.next();
		
		driver.switchTo().window(win2);
		driver.findElement(By.cssSelector("[type='tel']")).sendKeys("7209306831");
		
		//https://demoqa.com/droppable
		//act.dragAndDrop(source, target);
		
	}
	
	
	public void handleKeyboard() 
	{
		
		
		WebDriver driver = new EdgeDriver(); //launch the edge browser
		driver.manage().window().maximize();
		
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(300));
		//Implicit Waits
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		
		//KeyboardMouse
		Actions act = new Actions(driver);
		
		act.sendKeys("testuser").perform();
		//To Clear Text 
		act.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).sendKeys(Keys.DELETE).perform();
		act.sendKeys(Keys.TAB).perform(); //TAB
		
		act.sendKeys("pass123").perform();
		//act.sendKeys(Keys.ENTER).perform();
		
		
		
		
	}

}
