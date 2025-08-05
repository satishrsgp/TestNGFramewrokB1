package org.Abc;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import java.time.Duration;

public class TestNGAnnotations {

    // Place a order in flipkart - Test case
    //Login to the application
    // Open a connection to the Database
    //Select the item,place an order - Test code
    //Close a connection to the Database
    // Search for an pen - @Test
    //logout and close the application


    @BeforeTest
    public void LogintoApplication(){
        System.out.println("Login is Sucessfull -- @BeforeTest");
    }



    @Test
    public void OrderanItem(){
        System.out.println("Select the item,place an order --  @Test");

    }


    @AfterTest
    public void Logout(){
        System.out.println("logout and close the application -- @AfterTest");

    }

    @BeforeMethod
    public void OpenConnectionToDB(){
        System.out.println("Open a connection to the Database ---@BeforeMethod");
    }

    @AfterMethod
    public void CloseConnectionToDB(){
        System.out.println("Close a connection to the Database --- @AfterMethod");
    }

    @Test
    public void SecondTest(){
        System.out.println("Search for an pen ---- @Test");
    }

    @BeforeClass
    public void deletecookies(){
        System.out.println("TestNGAnnotation class Delete cookies --- @BeforeClass");
    }

    @AfterClass
    public void Addcookies(){
        System.out.println("estNGAnnotation clas Add cookies --- @AfterClass");
    }


    @BeforeSuite
    public void BeforeSuite(){
        System.out.println("Before Suite");
    }

    @AfterSuite
    public void AfterSuite(){
        System.out.println("After Suite");
    }







}
