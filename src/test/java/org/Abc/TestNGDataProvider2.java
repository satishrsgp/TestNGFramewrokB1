package org.Abc;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestNGDataProvider2 {

    @Test(dataProvider = "data",dataProviderClass = TestNGDataProviderfile.class)
    public void formtest(String firstname,String lastname) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://formy-project.herokuapp.com/form");
        driver.manage().window().maximize();

        boolean isloggedin = driver.getCurrentUrl().contains("inventory.html");
        if(isloggedin){
            Assert.assertTrue(true);
        }else{
            Assert.fail("Login failed");
        }
    }
}
