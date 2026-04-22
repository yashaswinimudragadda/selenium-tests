package com.test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Firsttest {
	public static void main(String[]args) {

		System.setProperty("webdriver.gecko.driver","c:\\seleniumjava\\geckodriver.exe");
		WebDriver wd=new FirefoxDriver();
		String x="http://demo.guru99.com/V1";
		wd.get(x);
		
		String actualtitle=wd.getTitle();
		System.out.println(actualtitle);
		
		String expectedTitle="GTPL Bank Home Page";
		
		if(actualtitle.contentEquals(expectedTitle)) {
			System.out.println("Test passed");
		}else {
			System.out.println("Test failed");
		}


	}
}
