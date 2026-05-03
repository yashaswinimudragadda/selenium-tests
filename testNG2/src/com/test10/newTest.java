package com.test10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.*;

public class newTest {

	WebDriver driver=new FirefoxDriver();
    @Test
    public void selectCheckbox() {
        driver.get("file:C:\\Users\\LENOVO\\OneDrive\\Desktop\\testing\\TestNG\\testNG10.html");
        WebElement dca = driver.findElement(By.id("dca"));
        dca.click();
        System.out.println("Checkbox clicked: " + dca.isSelected());
    }
}
