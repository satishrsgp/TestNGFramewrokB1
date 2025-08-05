package org.Abc;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class TestNGDataProviderDemo {

    WebDriver driver;

    @BeforeClass
    public void driverSetp(){
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @Test(dataProvider = "data",dataProviderClass = TestNGDataProviderfile.class)
    public void logintest(String username,String password) throws InterruptedException {
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();
        WebElement usernameEle = driver.findElement(By.id("user-name"));
        WebElement PasswordEle = driver.findElement(By.id("password"));
        WebElement loginbtn = driver.findElement(By.id("login-button"));

        usernameEle.sendKeys(username);
        Thread.sleep(2000);
        PasswordEle.sendKeys(password);
        Thread.sleep(2000);
        loginbtn.click();

        boolean isloggedin = driver.getCurrentUrl().contains("inventory.html");
        if(isloggedin){
            Assert.assertTrue(true);
        }else{
            Assert.fail("Login failed");
        }
    }

    @Test(dataProvider = "data",dataProviderClass = TestNGDataProviderfile.class)
    public void logintestWithStatus(String username,String password,boolean expectedStatus) throws InterruptedException {
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();
        WebElement usernameEle = driver.findElement(By.id("user-name"));
        WebElement PasswordEle = driver.findElement(By.id("password"));
        WebElement loginbtn = driver.findElement(By.id("login-button"));

        usernameEle.sendKeys(username);
        Thread.sleep(2000);
        PasswordEle.sendKeys(password);
        Thread.sleep(2000);
        loginbtn.click();

        boolean ActualStatus = driver.getCurrentUrl().contains("inventory.html");

        if(expectedStatus == ActualStatus ){
            Assert.assertTrue(true);
        }else{
            Assert.fail("Login failed");
        }
    }

    @Test(dataProvider = "data",dataProviderClass = TestNGDataProviderfile.class)
    public void logintestWithfourparam(String username,String password,boolean expectedStatus,String fothparam) throws InterruptedException {

        System.out.println("Parameter value:"+fothparam);
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();
        WebElement usernameEle = driver.findElement(By.id("user-name"));
        WebElement PasswordEle = driver.findElement(By.id("password"));
        WebElement loginbtn = driver.findElement(By.id("login-button"));

        usernameEle.sendKeys(username);
        Thread.sleep(2000);
        PasswordEle.sendKeys(password);
        Thread.sleep(2000);
        loginbtn.click();

        boolean ActualStatus = driver.getCurrentUrl().contains("inventory.html");

        if(expectedStatus == ActualStatus ){
            Assert.assertTrue(true);
        }else{
            Assert.fail("Login failed");
        }
    }

    @AfterClass
    public void driverteardown() throws InterruptedException {
        Thread.sleep(2000);
        driver.close();
    }


    @BeforeMethod
    public void beforemethod(){
        System.out.println("Before method executed");
    }

    @AfterMethod
    public void aftermethod(){
        System.out.println("after method executed");
    }
}
