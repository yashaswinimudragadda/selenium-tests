package com.test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Test6 {
	public static void main(String [] args) {
		System.setProperty("webdriver.gecko.driver","c:\\seleniumjava\\geckodriver.exe");
		WebDriver wd=new FirefoxDriver();
		String url="file:\\C:\\Users\\LENOVO\\OneDrive\\Desktop\\testing\\tableinputs.html";
		wd.get(url);
		
		String innerText=wd.findElement(By.xpath("//table/tbody/tr[2]/td[2]")).getText();
		System.out.println(innerText);
		
	}

}
