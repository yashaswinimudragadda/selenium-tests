
package com.test15;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.*;

public class newTest {

	WebDriver driver=new FirefoxDriver();
    @Test
    public void scrollPage() {
        driver.get("https://www.eenadu.net");
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 300)");
        js.executeScript("window.scrollBy(0, -150)");
        System.out.println("Page scrolled successfully.");
    }

}
