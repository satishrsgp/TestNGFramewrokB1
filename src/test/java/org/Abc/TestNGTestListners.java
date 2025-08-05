package org.Abc;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

//@Listeners(MytestListeners.class)
public class TestNGTestListners {


    // This test would pass
    @Test(priority = 1)
    public void Method1(){
        System.out.println("Executing Test method 1");
    }

    // This test would fail
    @Test(priority = 2)
    public void Method2(){
        System.out.println("Executing Test method 2");
        Assert.assertTrue(false);
    }


    //Test would skip
    @Test(priority = 3, dependsOnMethods = {"Method2"})
    public void Method3(){
        System.out.println("Executing method 3");
    }
}
