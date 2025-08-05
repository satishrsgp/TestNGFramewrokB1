package org.Abc;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.util.Date;

public class Utilities extends DriverScript {

    public void getScreenShot(){
        Date currentdate = new Date();
        String filename = currentdate.toString().replace(" ","-").replace(":","-");
        System.out.println(currentdate);
        TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
        File sourcefile = takesScreenshot.getScreenshotAs(OutputType.FILE); // Screenshot
        //C:\Users\Satish\Project
        File targetfile = new File("Screenshot\\Testing\\"+filename+".png");
        sourcefile.renameTo(targetfile); // Saves the file
    }
}
