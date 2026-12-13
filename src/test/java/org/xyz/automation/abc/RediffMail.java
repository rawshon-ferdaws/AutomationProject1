package org.xyz.automation.abc;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
public class RediffMail 
{
	WebDriver driver;
	
	@BeforeMethod
	public void launchBrowser() 
	{
		
		// Launch Microsoft Edge browser
        driver = new EdgeDriver();
        // Maximize browser
        driver.manage().window().maximize();
		
		// Page Load Timeout
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(300));
		
        // Implicit Wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
        
        // Navigate to Rediffmail login page
        driver.navigate().to("https://mail.rediff.com/cgi-bin/login.cgi"); //pass the url
	}
	
	@AfterMethod
	public void closeBrowser() 
	{
		//driver.close(); //will close only one active tab/window
		//driver.quit(); //will close all open tab/window

	}
	
	@Test
	public void validate_registration_functionality() 
	{
		// 1. Navigate to Registration Page
	    driver.findElement(By.xpath("//a[text()='Get a new Rediffmail ID']")).click();
		
	    // 2. Validate Full Name Placeholder
	    String full_name_textbox = driver.findElement(By.cssSelector("[placeholder='Enter your full name']")).getAttribute("placeholder");
	    Assert.assertEquals(full_name_textbox, "Enter your full name");
		
	    // 3. Validate Full Name Label
	    String full_name_text = driver.findElement(By.xpath("//label[text()='Full Name']")).getText();
	    Assert.assertEquals(full_name_text, "Full Name");
	    
	    // 4. Enter Full Name
	    driver.findElement(By.cssSelector("[placeholder='Enter your full name']")).sendKeys("Test User");
		
	    // 5. Enter Rediffmail ID 
	    driver.findElement(By.cssSelector("[placeholder='Enter Rediffmail ID']")).sendKeys("rusqa13579");
	    
	    // 6. Enter Password 
	    driver.findElement(By.cssSelector("[placeholder='Enter password']")).sendKeys("Rusaiba1357$");
	    
	    // 7. Retype Password 
	    driver.findElement(By.cssSelector("[placeholder='Retype password']")).sendKeys("Rusaiba1357$");
	    

	    List<WebElement> dropdowns = driver.findElements(By.xpath("//select[contains(@name,'DOB_')]"));
	    System.out.println(dropdowns.size());

	    for (WebElement dropdown : dropdowns)
	    {
	    	System.out.println(dropdown.getAttribute("name"));
	    	
	    }

	    // 8. Date of Birth - Day (verify select order)
	    new Select(driver.findElement(By.xpath("//select[contains(@name,'DOB_Day')]"))).selectByVisibleText("15");
	    
	    // 9. Date of Birth - Month (verify select order and option)
	    new Select(driver.findElement(By.xpath("//select[contains(@name,'DOB_Month')]"))).selectByIndex(4);
	    
	    // 10. Date of Birth - Year (verify select order)
	    new Select(driver.findElement(By.xpath("//select[contains(@name,'DOB_Year')]"))).selectByVisibleText("1996");
	    
	    // 11. Select Gender
	    driver.findElement(By.xpath("//label[text()='Female']")).click();
	    
	    // 12. Select Country
	    Select country = new Select(driver.findElement(By.xpath("//select[contains(@name,'country')]")));
	    country.selectByVisibleText("United States");
	    
	    // 13. Validate Country
	    Assert.assertTrue(country.getFirstSelectedOption().getText().contains("United States"));
	    
	    // 14. City Dropdown (verify name and option)
	    //new Select(driver.findElement(By.xpath("//select[contains(@name,'city')]"))).selectByVisibleText("Agra");
	    
	    // 14. Recovery Email (verify placeholder)
	    driver.findElement(By.cssSelector("[placeholder='Enter recovery email']")).sendKeys("qatest@gmail.com");
	    
	    // 15. No Alternate Email Checkbox (use exact locator after inspection)
	    driver.findElement(By.cssSelector("[type='checkbox']")).click();
	    
	    // 16. Scroll Down
	    Actions act = new Actions(driver);
	    act.sendKeys(Keys.PAGE_DOWN).perform();
	    
	    // 17. Security Question Dropdown
	    WebElement hintq = driver.findElement(By.xpath("//select[contains(@name,'hintq')]"));

	    // Explicit Wait
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));

	    // Wait until the dropdown is visible
	    wait.until(ExpectedConditions.visibilityOf(hintq));

	    // Select Security Question
	    Select hintq_dropdown = new Select(hintq);
	    hintq_dropdown.selectByVisibleText("What is your favourite food?");

	    // Validate selected Security Question
	    Assert.assertEquals(hintq_dropdown.getFirstSelectedOption().getText(), "What is your favourite food?");
	    
	    // 18. Validate Security Question
	    Assert.assertEquals(hintq_dropdown.getFirstSelectedOption().getText(), "What is your favourite food?");
	    
	    // 19. Security Answer (verify locator)
	    driver.findElement(By.xpath("//input[contains(@name,'hinta')]")).sendKeys("Fish");

	    // 20. Mother's Maiden Name (verify locator)
	    driver.findElement(By.xpath("//input[contains(@name,'mothername')]")).sendKeys("Lily");

	    // 21. Mobile Number (Validate Country Dialing Code)
	    Assert.assertEquals(driver.findElement(By.id("lbl_txt")).getText(), "+1");
	    driver.findElement(By.xpath("//input[contains(@name,'mobno')]")).sendKeys("7209406841");
		
	    
	    // 26. CAPTCHA - Complete manually

	    // 27. Create Account - Not clicking during practice
		
	    
		
	}
	@Test(enabled=false)
	public void validate_login_functionality() 
	{
		
		
		WebElement username_textbox = driver.findElement(By.id("login1"));
		username_textbox.sendKeys("testuser");
		//username_textbox.clear();
		
		//username_textbox.sendKeys("rawshon");
		
		driver.findElement(By.name("passwd")).sendKeys("pass123");
		driver.findElement(By.cssSelector("[type='checkbox']")).click();
		driver.findElement(By.xpath("//button[text()='Log In']")).click();
		
		
		
	}

}
