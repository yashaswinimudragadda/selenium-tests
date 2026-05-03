package com.test8;

import org.openqa.selenium.By;
import org.testng.annotations.Test;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.*;


public class newTest {

WebDriver driver=new FirefoxDriver();
    @Test
    public void extractTableCell() {
        driver.get("file:C:\\Users\\LENOVO\\OneDrive\\Desktop\\testing\\TestNG\\table.html");
        String value = driver.findElement(By.xpath("//table/tbody/tr[2]/td[2]")).getText();
        System.out.println("Cell value: " + value);
    }

}
