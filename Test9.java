package com.test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Test9 {
	public static void main(String args[])
	{
		System.setProperty("webdriver.gecko.driver","c:/seleniumjava/geckodriver.exe");
		WebDriver wd=new FirefoxDriver();
		String baseurl="file:\\C:\\Users\\LENOVO\\OneDrive\\Desktop\\testing\\radiobuttontesting.html";
		    wd.get(baseurl);
		    WebElement radio2=wd.findElement(By.xpath("//input[@value='cheque']"));
		         radio2.click();
		    System.out.println("Clicked");		
	}


}
