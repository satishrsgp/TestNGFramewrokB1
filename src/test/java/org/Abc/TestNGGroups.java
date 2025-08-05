package org.Abc;

import org.testng.annotations.AfterGroups;
import org.testng.annotations.BeforeGroups;
import org.testng.annotations.Test;

public class TestNGGroups {

    @Test(groups = {"Security","Sanity"})
    public void BankApplicationLogin(){
        System.out.println("BankApplicationLogin");
    }

    @Test(groups={"Account","Sanity"})
    public void ManageAccount(){
        System.out.println("ManageAccount");
    }

    @Test(groups={"Account","Transaction"})
    public void Deposits(){
        System.out.println("Deposits");
    }

    @Test(groups={"Account","Transaction","Smoke","Regression"})
    public void Withdraw(){
        System.out.println("Withdraw");
    }

    @Test(groups = {"Security"})
    public void Security(){
        System.out.println("Security");
    }

    @Test(groups = {"Security"})
    public void BankApplicationLogout(){
        System.out.println("Bank Application Logout");
    }

    @BeforeGroups(value = "Transaction")
    public void BeforeGroup(){
        System.out.println("Before group executed");
    }

    @AfterGroups(value = "Transaction")
    public void AfterGroup(){
        System.out.println("After group executed");
    }

    @BeforeGroups(value = "Regression")
    public void BeforeGroup1(){
        System.out.println("Regression Before group executed");
    }

    @AfterGroups(value = "Regression")
    public void AfterGroup1(){
        System.out.println("Regression After group executed");
    }





}
