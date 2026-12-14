package org.wipro.auto.saucedemo.testcase;

import org.testng.annotations.Test;
import org.wipro.auto.saucedemo.base.InitiateBrowser;
import org.wipro.auto.saucedemo.data.DataProvider;
import org.wipro.auto.saucedemo.page.LoginPage;
import org.wipro.auto.saucedemo.page.LoginPage_PF;
import org.wipro.auto.saucedemo.page.RegisterPage;

public class RegisterScenario extends InitiateBrowser
{
	
	@Test
	public void tc03_validate_register_functionality_valid_credentials() throws Exception
	{
		RegisterPage reg = new RegisterPage(driver); 
		reg.click_newrediffmailid_link();
		reg.enter_fullname_textfield("Rawshon");
		reg.enter_rediffmailid_textfield("rawshon@rediffmail.com");
		reg.select_dob_day_dropdown("05");
		
		
		
		
	}
	
	@Test(dataProvider="register", dataProviderClass=DataProvider.class)
	public void tc04_validate_register_functionality_valid_credentials(String fullname, String email, String day) throws Exception
	{
		RegisterPage reg = new RegisterPage(driver); 
		reg.click_newrediffmailid_link();
		reg.enter_fullname_textfield(fullname);
		reg.enter_rediffmailid_textfield(email);
		reg.select_dob_day_dropdown(day);
		
		
		
		
	}

}
