package org.wipro.auto.saucedemo.data;

import org.wipro.auto.saucedemo.data.DataProvider;

public class DataProvider 
{
	 @org.testng.annotations.DataProvider(name="login")
	public Object[][] login_data() 
	{
		//String data1= "user1";
		//Object[] data2 = {"user1", "pass1"}; //1-dimensional array
		Object[][] data3 = {{"user1", "pass1"}, {"user2", "pass2"}, {"user3", "pass3"}}; //2 dimensional array
		return data3;
	}
	 
	 @org.testng.annotations.DataProvider(name="register")
		public Object[][] register_data() 
		{
			//String data1= "user1";
			//Object[] data2 = {"user1", "pass1"}; //1-dimensional array
			Object[][] data3 = {{"Nur", "nur@rediffmail", "07"}, {"Farid", "farid@rediffmail", "09"}, {"Aleen", "aleen@rediffmail", "10"}}; //2 dimensional array
			return data3;
		}


}
