package com.test12;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;
import java.util.List;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.*;


public class newTest {
	WebDriver driver=new FirefoxDriver();
    @Test
    public void selectMultipleOptions() {
        driver.get("file:C:\\Users\\LENOVO\\OneDrive\\Desktop\\testing\\TestNG\\testNG12.html");
        WebElement dropdown = driver.findElement(By.id("cars"));
        Select select = new Select(dropdown);
        if (select.isMultiple()) {
            select.selectByVisibleText("volvo");
            select.selectByVisibleText("audi");
            select.selectByVisibleText("opel");
        }
        List<WebElement> selected = select.getAllSelectedOptions();
        for (WebElement option : selected) {
            System.out.println("Selected option: " + option.getText());
        }
    }

}
