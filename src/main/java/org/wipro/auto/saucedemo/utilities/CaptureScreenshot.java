package org.wipro.auto.saucedemo.utilities;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class CaptureScreenshot 
{
	public static void testresult(WebDriver driver, String name) throws Exception 
	{
		
		TakesScreenshot ts = (TakesScreenshot) driver; //will take screenshot
		File f = ts.getScreenshotAs(OutputType.FILE); //store or virtually installed somewhere
		File fd = new File("./screenshot/" + name + ".png"); //create folder and place it
		FileUtils.copyFile(f, fd);
		
		//String loc = "Hyderabad";
		//System.out.println("I live in the city: " + loc + " This is IT city");
		
	
	}
	

}
