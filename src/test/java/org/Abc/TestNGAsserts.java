package org.Abc;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

@Test
public class TestNGAsserts {

    @Test
    public void VerifyTitle() throws InterruptedException {
        SoftAssert softAssert = new SoftAssert();
        String ExpectedTitle = "Online Shoppingg Site for Mobiles, Electronics, Furniture, Grocery, Lifestyle, Books & More. Best Offers!";
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.flipkart.com/");
        String ActualTitle = driver.getTitle();
        softAssert.assertEquals(ActualTitle,ExpectedTitle,"Title Mismatched");

        //Step 1
        if(ExpectedTitle.equals(ActualTitle)){
            System.out.println("Title Matched");
            softAssert.assertTrue(true);
        }else{
            System.out.println("Title mismatched");
            softAssert.assertTrue(false); //sofassert
            //Assert.assertEquals(ExpectedTitle,ActualTitle); // Hard assert
        }
        Thread.sleep(2000);
        //Step 2
        String ExpectedLoginText = "Login2";
        String ActualloginText = driver.findElement(By.xpath("//div[@class='_1Us3XD']//a[@title='Login']")).getDomAttribute("title");
        softAssert.assertEquals(ActualloginText,ExpectedLoginText,"Login text mismatched");
        System.out.println("Login text verified");

        //Setp 3
        String ExpectedLogin1Text = "Login";
        String Actuallogin1Text = driver.findElement(By.xpath("//div[@class='_1Us3XD']//a[@title='Login']")).getDomAttribute("title");
        softAssert.assertEquals(Actuallogin1Text,ExpectedLogin1Text,"Login text mismatched");
        System.out.println("Login text verified");
        driver.quit();
        softAssert.assertAll();
    }
}
