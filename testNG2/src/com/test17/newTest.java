package com.test17;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import org.testng.annotations.Test;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.*;
public class newTest {

	WebDriver driver=new FirefoxDriver();
    @Test
    public void fetchDatabaseRecords() {
        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/demobase", "root", "brilliant");
            System.out.println("Connection Success");
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM myemp");
            while (rs.next()) {
                System.out.println(rs.getInt(1) + "\t" + rs.getString(2) + "\t" + rs.getInt(3) + "\t" + rs.getString(4));
            }
            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

}
