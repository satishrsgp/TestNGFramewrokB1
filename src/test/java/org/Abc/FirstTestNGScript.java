package org.Abc;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class FirstTestNGScript {


    // Open a browser and navigate to some application
    // Login to the application
    //close the browser


/*    public static void main(String[] args) {
        // Open a browser and navigate to some application
        // Login to the application
        //close the browser
    }*/


    // priority is set zero
    @Test(priority = 1, description = "This test is to open a browser")
    public void openBrowser(){
        System.out.println("Open a browser and navigate to some application");
    }


    @Test(groups = {"Security"})
    public void login(){
        System.out.println("Login to the application");
    }

    @Test
    public void logout(){
        System.out.println("close the browser");
    }

    @BeforeClass
    public void deletecookies(){
        System.out.println("FirstTestNG class Delete cookies --- @BeforeClass");
    }

    @AfterClass
    public void Addcookies(){
        System.out.println("FirstTestNG clas Add cookies --- @AfterClass");
    }

}
