package org.wipro.auto.saucedemo.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.wipro.auto.saucedemo.utilities.ReadPropertiesFile;

public class LoginPage 
{
	WebDriver driver; //GV //Instance variable
	
	//Constructor
	public LoginPage(WebDriver driver) 
	{
		this.driver= driver;
	}

	//Rediff Mail
	public void enter_username_textfield(String username) throws Exception 
	{
		WebElement username_textfield= driver.findElement(By.id(ReadPropertiesFile.element_properties("login_username_textfield_id")));
		username_textfield.sendKeys(username);
	}
	
	public void enter_password_textfield(String password) throws Exception 
	{
		WebElement password_textfield= driver.findElement(By.name(ReadPropertiesFile.element_properties("login_password_textfield_name")));
		password_textfield.sendKeys(password);
	}
	
	public void click_rememberme_checkbox() throws Exception 
	{
		WebElement rememberme_checkbox= driver.findElement(By.cssSelector(ReadPropertiesFile.element_properties("login_rememberme_checkbox_css")));
		rememberme_checkbox.click();
	}
	
	public void click_login_button() throws Exception 
	{
		WebElement login_button= driver.findElement(By.xpath(ReadPropertiesFile.element_properties("login_login_button_xpath")));
		login_button.click();
	}
	
	
	//Sauce Demo
	/*
	public void enter_username_textfield(String username) throws Exception 
	{
		WebElement username_textfield= driver.findElement(By.id(ReadPropertiesFile.element_properties("login_username_textfield_id")));
		username_textfield.sendKeys(username);
	}
	
	public void enter_password_textfield(String password) throws Exception 
	{
		WebElement password_textfield= driver.findElement(By.name(ReadPropertiesFile.element_properties("login_password_textfield_name")));
		password_textfield.sendKeys(password);
	}
	
	
	public void click_login_button() throws Exception 
	{
		WebElement login_button= driver.findElement(By.cssSelector(ReadPropertiesFile.element_properties("login_login_css")));
		login_button.click();
	}
	*/

}
