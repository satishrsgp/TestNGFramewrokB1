package org.Abc;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.security.PublicKey;

@Test
public class TestNGDependsOnMethods {

    @Test(priority = 1)
    public void login(){
        System.out.println("Login to Flipkart");
        Assert.assertTrue(false);
    }

    @Test(priority = 2,dependsOnMethods = {"login"})
    public void SearchForAnItem(){
        System.out.println("Search for an Item");
        Assert.assertTrue(true);
    }

    @Test(priority = 3,dependsOnMethods = {"login","SearchForAnItem"})
    public void AddToKart(){
        System.out.println("Adding an Item to kart");
        Assert.assertTrue(true);
    }

    @Test(priority = 4,dependsOnMethods = {"login","SearchForAnItem","AddToKart"})
    public void Payment(){
        System.out.println("Payment checkout");
    }

    @Test(priority = 5,dependsOnMethods = {"login"})
    public void logout(){
        System.out.println("Logout from flipkart");
    }
}
