package com.test11;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
//import com.test11.BaseTest;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.*;


public class newTest {
	WebDriver driver=new FirefoxDriver();
    @Test
    public void selectRadioOption() {
        driver.get("file:C:\\Users\\LENOVO\\OneDrive\\Desktop\\testing\\TestNG\\testNG11.html");
        WebElement cheque = driver.findElement(By.xpath("//input[@value='cheque']"));
        cheque.click();
        System.out.println("Selected radio button: cheque");
    }


}
