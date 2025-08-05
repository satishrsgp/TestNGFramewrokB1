package PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class LoginPage2 {
    WebDriver driver;

    public LoginPage2(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//input[@placeholder='Username']")
    WebElement Username_ele; // Driver.findElement

    @FindBy(xpath = "//input[@placeholder='Password']")
    @CacheLookup
    WebElement Password_ele;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement Login_ele;

    @FindBy(tagName = "a")
    List<WebElement> links; // Driver.findElements


    @FindBy(xpath = "//input[@placeholder='Username']")
    @CacheLookup
    private WebElement username;
    @FindBy(xpath = "//input[@placeholder='Password']")
    @CacheLookup
    private WebElement password;
    @FindBy(xpath = "//button[normalize-space()='Login']")
    @CacheLookup
    private WebElement login;
    @FindBy(xpath = "//p[@class='oxd-text oxd-text--p orangehrm-login-forgot-header']")
    @CacheLookup
    private WebElement forgotYourPassword;


    //Actions
    //Methods to perform actions
    public void setUserName(String username) {
        Username_ele.sendKeys(username);
    }

    public void setPassword(String password) {
        Password_ele.sendKeys(password);
    }

    public void loginClick() {
        Login_ele.click();
    }

    public void loginorgangeHRM(String un,String pass)
    {
        username.sendKeys(un);
        password.sendKeys(pass);
        login.click();
    }

    public void clickonforgotpassword(){
        forgotYourPassword.click();
    }
}
