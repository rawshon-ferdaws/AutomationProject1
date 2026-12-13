package org.wipro.auto.saucedemo.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.wipro.auto.saucedemo.utilities.ReadPropertiesFile;

public class LoginPage_PF 
{
	WebDriver driver; //GV
	
	public LoginPage_PF(WebDriver driver) 
	{
		this.driver= driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="login1")
	WebElement username_textfield;
	
	@FindBy(name="passwd")
	WebElement password_textfield;
	
	@FindBy(css="[type='checkbox']")
	WebElement rememberme_checkbox;
	
	@FindBy(xpath="//button[text()='Log In']")
	WebElement login_button;
	

	//Rediff Mail
	public void enter_username_textfield(String username) throws Exception 
	{
		//WebElement username_textfield= driver.findElement(By.id(ReadPropertiesFile.element_properties("login_username_textfield_id")));
		username_textfield.sendKeys(username);
	}
	
	public void enter_password_textfield(String password) throws Exception 
	{
		//WebElement password_textfield= driver.findElement(By.name(ReadPropertiesFile.element_properties("login_password_textfield_name")));
		password_textfield.sendKeys(password);
	}
	
	public void click_rememberme_checkbox() throws Exception 
	{
		//WebElement rememberme_checkbox= driver.findElement(By.cssSelector(ReadPropertiesFile.element_properties("login_rememberme_checkbox_css")));
		rememberme_checkbox.click();
	}
	
	public void click_login_button() throws Exception 
	{
		//WebElement login_button= driver.findElement(By.xpath(ReadPropertiesFile.element_properties("login_login_button_xpath")));
		login_button.click();
	}
	
	

}
