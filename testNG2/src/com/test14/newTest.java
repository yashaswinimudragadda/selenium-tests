package com.test14;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.*;

public class newTest {

	WebDriver driver=new FirefoxDriver();
    @Test
    public void verifyTextAreaValue() {
        driver.get("file:C:\\Users\\LENOVO\\OneDrive\\Desktop\\testing\\TestNG\\testNG14.html");
        WebElement textarea = driver.findElement(By.name("ta"));
        textarea.sendKeys("nipuna");
        String actualValue = textarea.getAttribute("value");
        Assert.assertEquals(actualValue, "nipuna", "Textarea value mismatch!");
    }

}
