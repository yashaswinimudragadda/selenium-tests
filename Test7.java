package com.test;
//nested table testing 

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;


public class Test7 {
	public static void main(String[] args) 
	{


		System.setProperty("webdriver.gecko.driver","c:\\seleniumjava\\geckodriver.exe");
	String baseUrl = "file:\\C:\\Users\\LENOVO\\OneDrive\\Desktop\\testing\\nestedtable.html";
		WebDriver driver = new FirefoxDriver();

		driver.get(baseUrl);
		String innerText=driver.findElement(By.xpath("//table/tbody/tr[2]/td[2]/table/tbody/tr[2]/td[2]")).getText(); 		
	        System.out.println(innerText); 
		driver.quit();
	}



}
