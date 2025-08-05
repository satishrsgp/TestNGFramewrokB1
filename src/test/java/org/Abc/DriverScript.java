package org.Abc;

import org.checkerframework.checker.units.qual.C;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class DriverScript {

    public static WebDriver driver;
    @BeforeSuite
    public void LaunchBrowser(){
        driver = new ChromeDriver();
    }

    @AfterSuite
    public void CloseBroser(){
        driver.close();
    }


}
