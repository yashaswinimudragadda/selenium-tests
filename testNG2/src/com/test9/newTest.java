package com.test9;

import org.openqa.selenium.By;
import org.testng.annotations.Test;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.*;


public class newTest {

WebDriver driver=new FirefoxDriver();
    @Test
    public void extractNestedCell() {
        driver.get("http://demo.guru99.com/test/accessing-nested-table.html");
        String text = driver.findElement(By.xpath("//table/tbody/tr[2]/td[2]/table/tbody/tr/td[2]")).getText();
        System.out.println("Nested table cell text: " + text);
    }

}
