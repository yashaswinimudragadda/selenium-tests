package com.guru99;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.WebElement;


public class pageopen {
	//url testing
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.gecko.driver","c:\\seleniumjava\\geckodriver.exe");
		WebDriver wd=new FirefoxDriver();
		
		String baseUrl="http://demo.guru99.com/V1";
		wd.get(baseUrl);
		wd.findElement(By.partialLinkText("here")).click();
		WebElement x=wd.findElement(By.name("emailid"));
		x.sendKeys("hello.world@gmail.com");
		wd.findElement(By.name("btnLogin")).click();

		
	
		
				

	}
}

