package org.Abc;

import org.testng.annotations.DataProvider;

import java.lang.reflect.Method;

public class TestNGDataProviderfile {


   /* @DataProvider(name = "data")
    public Object[][] Logindata(){
        // multi dimention array
        Object[][] dataset = new Object[3][2];

        // first row
        dataset[0][0] = "standard_user";
        dataset[0][1] = "secret_sauce";

        //Second row
        dataset[1][0] = "locked_out_user";
        dataset[1][1] = "secret_sauce";

        //Third row
        dataset[2][0] = "problem_user";
        dataset[2][1] = "secret_sauce";

        return dataset;
    }*/

    @DataProvider(name = "data")
    public Object[][] testdatawithstatus(Method mathodname) {
        Object[][] dataset = new Object[0][];

        if (mathodname.getName().equals("logintest")) {
            dataset = new Object[][]{
                    {"standard_user", "secret_sauce"},
                    {"locked_out_user", "secret_sauce"},
                    {"problem_user", "secret_sauce"}
            };
        } else if (mathodname.getName().equals("logintestWithStatus")) {
            dataset = new Object[][]{
                    {"standard_user", "secret_sauce", true},
                    {"locked_out_user", "secret_sauce", false},
                    {"problem_user", "secret_sauce", true}
            };
        } else if (mathodname.getName().equals("logintestWithfourparam")) {
            dataset = new Object[][]{
                    {"standard_user", "secret_sauce", true,"forth"},
                    {"locked_out_user", "secret_sauce", false,"forth"},
                    {"problem_user", "secret_sauce", true,"forth"}
            };
        }else if (mathodname.getName().equals("formtest")) {
            dataset = new Object[][]{
                    {"standard_user", "secret_sauce", true,"forth"},
                    {"locked_out_user", "secret_sauce", false,"forth"},
                    {"problem_user", "secret_sauce", true,"forth"}
            };
        }

        return dataset;
    }
}
