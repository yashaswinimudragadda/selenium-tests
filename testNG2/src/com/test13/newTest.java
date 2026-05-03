package com.test13;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;
//import nipunasel.BaseTest;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.*;


public class newTest {

WebDriver driver=new FirefoxDriver();
    @Test
    public void selectDropdownOption() {
        driver.get("file:C:\\Users\\LENOVO\\OneDrive\\Desktop\\testing\\TestNG\\testNG13.html");
        Select select = new Select(driver.findElement(By.id("cars")));
        select.selectByValue("opel");
        System.out.println("Selected Opel from dropdown.");
    }
}
