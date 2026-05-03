package com.test6;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;


public class newTest {

WebDriver driver=new FirefoxDriver();

  @Test

  public void testHello() {
	  driver.get("https://demoqa.com/alerts");
      WebElement e=driver.findElement(By.id("alertButton"));
      Actions act = new Actions(driver);
      act.moveToElement(driver.findElement(By.id("alertButton"))).click().perform();
      System.out.println("Alert accepted successfully!");
  }


}
