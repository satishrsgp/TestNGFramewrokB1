package PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
    WebDriver driver;

    //Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    //Locators
    private By username_loc = By.xpath("//input[@placeholder='Username']");
    private By Password_loc = By.xpath("//input[@placeholder='Password']");
    private By loginbutton_loc =By.xpath("//button[@type='submit']");



//input[@placeholder='Username']
//input[@placeholder='Password']
//button[normalize-space()='Login']


    //Actions
    //Methods to perform actions
    public void setUserName(String username){
        driver.findElement(username_loc).sendKeys(username);
    }

    public void setPassword(String password){
        driver.findElement(Password_loc).sendKeys(password);
    }

    public void loginClick(){
        driver.findElement(loginbutton_loc).click();
    }
}
