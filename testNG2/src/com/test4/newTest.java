package com.test4;

import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;


public class newTest {
	WebDriver driver=new FirefoxDriver();
	@Test
	public void testHello() 
	{
	String url = "http://demo.guru99.com/V1";
	driver.get(url);
	 System.out.println("Opened: " + driver.getTitle());
	  }
}
