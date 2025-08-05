package org.Abc;

import org.testng.SkipException;
import org.testng.annotations.Test;

import javax.sound.midi.Soundbank;

public class TestNGSkipTest {
    boolean DBconnection = false;

    @Test(enabled = false)
    public void skiptest1(){
        System.out.println("This test is incomplete");
    }

    @Test(enabled = false,groups = {"regression"})
    public  void Skiptest2(){
        System.out.println("This is legacy code. functionality got changed and this should not be executed");
    }

    @Test
    public void skiptest3(){
        if(DBconnection){
            System.out.println("DB connected");
        }else{
            System.out.println("DB connection failed");
            throw new SkipException("DB connection failed");
        }

        System.out.println("Some validation steps to the check the functionality");
        // Some validation steps to the check the functionality

    }


}
