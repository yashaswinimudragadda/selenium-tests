package com.test16;

import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class newTest {
    
    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void captureScreenshot() {
        try {
            driver.get("http://demo.guru99.com/V4/");
            
            // Cast the driver to TakesScreenshot interface
            TakesScreenshot ts = (TakesScreenshot) driver;
            
            // Capture the screenshot as a temporary file
            File src = ts.getScreenshotAs(OutputType.FILE);
            
            // Define the destination path
            // Tip: Ensure the "C:\mt\" folder exists on your PC first!
            File dest = new File("C:\\mt\\test.png");
            
            // Copy file to destination
            FileUtils.copyFile(src, dest);
            
            System.out.println("Screenshot saved successfully at: " + dest.getAbsolutePath());
            
        } catch (IOException e) {
            System.out.println("Failed to save screenshot: " + e.getMessage());
        }
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}