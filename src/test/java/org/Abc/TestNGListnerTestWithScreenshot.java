package org.Abc;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestNGListnerTestWithScreenshot extends DriverScript {

    @Test
    public void VerifyTitle(){
        driver.get("https://www.flipkart.com/");
        //Assert.assertEquals("Test",driver.getTitle());
        Assert.assertTrue(false);

    }
}
