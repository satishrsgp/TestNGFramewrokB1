package org.Abc;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;


public class TestNGReport {

    //@Test(retryAnalyzer = TestNGRetry.class)
    @Test
    public  void testPass(){
        Reporter.log("Test passed");
        System.out.println("Test passed");
    }

    //@Test(retryAnalyzer = TestNGRetry.class)
    @Test
    public  void testFail(){
        Reporter.log("Test Failed");
        System.out.println("Test Failed");
        Assert.assertTrue(false);
    }

    //@Test(dependsOnMethods = {"testFail"},retryAnalyzer = TestNGRetry.class)
    @Test
    public  void teseSkip(){
        Reporter.log("Test Skipped");
        System.out.println("Test Skipped");
    }
}
