package com.test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.WebElement;



public class Test5 {
	// automatic checking the new registation 
	public static void main(String [] args) {
		System.setProperty("webdriver.gecko.driver","c:\\seleniumjava\\geckodriver.exe");
		WebDriver wd=new FirefoxDriver();
		
		String baseUrl="http://demo.guru99.com/V1";
		wd.get(baseUrl);
		wd.findElement(By.partialLinkText("here")).click();
		WebElement x= wd.findElement(By.name("emailid"));
		x.sendKeys("abc1234@gmail.com");
		wd.findElement(By.name("btnLogin")).click();
	
	}

}
