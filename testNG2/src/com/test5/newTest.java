package com.test5;

import org.testng.annotations.Test;

import org.testng.annotations.*;
import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert; 


public class newTest {
	WebDriver driver1=new FirefoxDriver();
    @Test
    public void verifyNewToursTitle() {
        String url = "http://demo.guru99.com/test/newtours";
        driver1.get(url);
        String actualTitle = driver1.getTitle();
        String expectedTitle = "Welcome: Mercury Tours";
        Assert.assertEquals(actualTitle, expectedTitle, "Title verification failed!");
        
    }

}
