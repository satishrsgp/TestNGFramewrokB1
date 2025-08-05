package org.Abc;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.time.Duration;

public class SwaglasLogin {
    // Open a browser and navigate to some application
    // Login to the application
    //close the browser
    public WebDriver driver;

    @Test(priority = 1)
    public void openapplication(){
        driver =new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://www.saucedemo.com/");
    }

    @Test(priority = 2)
    public void login() throws InterruptedException {
        Thread.sleep(2000);
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        Thread.sleep(2000);
        driver.findElement(By.id("login-button")).click();
    }

    @Test(priority = 3)
    public void closeBrowser(){
        driver.quit();
    }
}
