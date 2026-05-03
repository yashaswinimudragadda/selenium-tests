package com.test7;

import org.openqa.selenium.By;
import org.testng.annotations.Test;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.*;



public class newTest {

WebDriver driver2=new FirefoxDriver();
    @Test
    public void clickRegisterLink() {
        driver2.get("http://demo.guru99.com/test/newtours");
        driver2.findElement(By.partialLinkText("Register")).click();
        System.out.println("Navigated to: " + driver2.getTitle());
    }


}
