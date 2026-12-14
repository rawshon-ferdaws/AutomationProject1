package org.wipro.auto.saucedemo.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.wipro.auto.saucedemo.utilities.ReadPropertiesFile;

public class RegisterPage 
{
	WebDriver driver; //GV //Instance variable
	
	//Constructor
	public RegisterPage(WebDriver driver) 
	{
		this.driver= driver;
	}
	
	public void click_newrediffmailid_link() throws Exception 
	{
		WebElement newrediffmailid_link= driver.findElement(By.xpath(ReadPropertiesFile.element_properties("login_newrediffmailid_xpath")));
		newrediffmailid_link.click();
	}

	//Rediff Mail
	public void enter_fullname_textfield(String fullanme) throws Exception 
	{
		WebElement fullname_textfield= driver.findElement(By.cssSelector(ReadPropertiesFile.element_properties("register_fullname_textfield_css")));
		fullname_textfield.sendKeys(fullanme);
	}
	
	public void enter_rediffmailid_textfield(String rediffmail) throws Exception 
	{
		WebElement rediffmailid_textfield= driver.findElement(By.cssSelector(ReadPropertiesFile.element_properties("register_rediffmailid_css")));
		rediffmailid_textfield.sendKeys(rediffmail);
	}
	public void select_dob_day_dropdown(String day) throws Exception 
	{
		WebElement dob_day_dropdown= driver.findElement(By.cssSelector(ReadPropertiesFile.element_properties("register_dob_day_css")));
		Select dob_day = new Select(dob_day_dropdown);
		dob_day.selectByVisibleText(day);
		
	}
	
	
	
	
	

}
