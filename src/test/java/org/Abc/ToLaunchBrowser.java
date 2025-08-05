package org.Abc;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ToLaunchBrowser {
    public WebDriver driver;

    @Parameters({"browser","url"})
    @Test
    public void launchbrowser(String browservalue,String urlvalue){

        String Browser =browservalue; // This value should picked from the config file - -XML
        System.out.println(Browser);
        WebDriver driver = null;

        if(Browser.equals("Chrome")){
            driver = new ChromeDriver();
        } else if (Browser.equals("Edge")) {
            driver = new EdgeDriver();
        }else if (Browser.equals("Firefox")) {
            driver = new FirefoxDriver();
        }
        driver.get(urlvalue);
        String flipkart_title = driver.getTitle();
        System.out.println("Browser name: "+browservalue+"Title is : "+ flipkart_title);
        driver.close();
    }


}
