package org.wipro.auto.saucedemo.utilities;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Properties;

public class ReadPropertiesFile 
{
	public static String config_properties(String key) throws Exception 
	{
		FileReader fr = new FileReader("src/test/resources/data/config.properties");
		
		Properties prop = new Properties();
		prop.load(fr);
		return prop.get(key).toString();
		
		
	}
	
	
	
		public static String element_properties(String key) throws Exception 
		{
			FileReader fr = new FileReader("src/test/resources/data/element.properties");
			
			Properties prop = new Properties();
			prop.load(fr);
			return prop.get(key).toString();
			
			
		}

}
