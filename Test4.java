package com.test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;


public class Test4 {
	//url testing
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.gecko.driver","c:\\seleniumjava\\geckodriver.exe");
		WebDriver wd=new FirefoxDriver();
		
		String baseUrl="http://demo.guru99.com/V1";
		wd.get(baseUrl);
		wd.findElement(By.partialLinkText("here")).click();
	
		
				

	}


}
