package com.test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;



public class Test8 {

	public static void main(String args[])
	{
		System.setProperty("webdriver.gecko.driver","c:\\seleniumjava\\geckodriver.exe");
		WebDriver wd=new FirefoxDriver();
			String baseurl="file:\\C:\\Users\\LENOVO\\OneDrive\\Desktop\\testing\\checkboxtesting.html";
		    wd.get(baseurl);
		    WebElement check1=wd.findElement(By.xpath("//input[@id='dca']"));
		         check1.click();
		    System.out.println("Clicked");
}


}
