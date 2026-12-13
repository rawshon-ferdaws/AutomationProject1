package org.wipro.auto.saucedemo.testcase;

import org.wipro.auto.saucedemo.data.DataProvider;
import org.testng.annotations.Test;
import org.wipro.auto.saucedemo.base.InitiateBrowser;
import org.wipro.auto.saucedemo.page.LoginPage;
import org.wipro.auto.saucedemo.page.LoginPage_PF;

public class LoginScenario_DD extends InitiateBrowser
{
	//Rediff Mail
	/*
	//webdriver as GV
	@Test
	public void tc01_validate_login_functionality_valid_credentials() throws Exception
	{
		LoginPage login = new LoginPage(driver); //webdriver as LV
		login.enter_username_textfield("testuser");
		login.enter_password_textfield("pas123");
		login.click_rememberme_checkbox();
		//login.click_login_button();
		
		//Cannot invoke "org.openqa.selenium.WebDriver.findElement(org.openqa.selenium.By)" 
		//because "this.driver" is null
	}
	*/
	
	//Sauce Demo
	/*
	@Test
	public void tc01_validate_login_functionality_valid_credentials() throws Exception
	{
		LoginPage login = new LoginPage(driver); //webdriver as LV
		login.enter_username_textfield("standard_user");
		login.enter_password_textfield("secret_sauce");
		
		//login.click_login_button();
		
		
	}
	*/
	
	
	
	@Test(dataProvider="login", dataProviderClass=DataProvider.class)
	public void tc02_validate_login_functionality_invalid_credentials(String uname, String pass) throws Exception
	{
		LoginPage_PF login = new LoginPage_PF(driver); //webdriver as LV //DataDriven
		login.enter_username_textfield(uname);
		login.enter_password_textfield(pass);
		login.click_rememberme_checkbox();
		//login.click_login_button();
				
	}
	
	
}
