package com.test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;



public class Test2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.gecko.driver","c:\\seleniumjava\\geckodriver.exe");
		WebDriver wd=new FirefoxDriver();
		
		String baseUrl="http://www.facebook.com";
		String tagName="";
		
		wd.get(baseUrl);
		tagName=wd.findElement(By.id("_R_oiqjbjb9pb6amH1_")).getTagName();
		System.out.println(tagName);

	}

}
