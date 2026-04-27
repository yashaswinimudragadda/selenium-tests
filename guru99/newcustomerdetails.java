
package com.guru99;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;


public class newcustomerdetails {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.gecko.driver","c:\\seleniumjava\\geckodriver.exe");
		WebDriver wd=new FirefoxDriver();
		
		String baseUrl="http://demo.guru99.com/V1";
		wd.get(baseUrl);
		WebElement x=wd.findElement(By.name("uid"));
		x.sendKeys("mngr660023");
		WebElement y=wd.findElement(By.name("password"));
		y.sendKeys("EpasYju");
		wd.findElement(By.name("btnLogin")).click();
		wd.findElement(By.partialLinkText("New Customer")).click();
		WebElement cn=wd.findElement(By.name("name"));
		cn.sendKeys("gurutester");
		


		
	
		
				

	}


}
