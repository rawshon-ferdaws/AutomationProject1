package org.xyz.automation.abc;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductList_Webelements 
{
	@Test
	public void productlist() 
	{
			//ctrl+shift+o to import all the required classes
			WebDriver driver = new EdgeDriver();

            // Open SauceDemo website
            driver.get("https://www.saucedemo.com/");

            // Maximize browser
            driver.manage().window().maximize();

            // Enter username
            driver.findElement(By.id("user-name")).sendKeys("standard_user");

            // Enter password
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            
            //fetch login button
            Assert.assertEquals(driver.findElement(By.id("login-button")).getAttribute("value"), "Login");
            System.out.println(driver.findElement(By.id("login-button")).getLocation());

            // Click Login button
            driver.findElement(By.id("login-button")).click();
            
            //this is for single product
            //WebElement product1 = driver.findElement(By.xpath("//div[text()='Sauce Labs Backpack']"));
            //product1.click();
            
            //multiple products
            List<WebElement> product_list = driver.findElements(By.cssSelector("[class='inventory_item_name ']"));
            //[p1, p2, p3,..] having duplicate product values in the list, ordered sequence
            System.out.println(product_list.size());
            
            for(WebElement list : product_list) 
            {
            	System.out.println(list.getText());
            	
            }
            
            for(int i=0; i<=10; i++) 
            {
            	System.out.println(i);
            	
            }
            //product_list.get(1).click();

            // Verify successful login
            //Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"));

        
            // Close browser
            //driver.quit();
		
		
		
		
		
		
		
		
		
	}

}
