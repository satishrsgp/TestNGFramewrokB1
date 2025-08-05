package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTestcase {
    WebDriver driver;

    @BeforeTest
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void logintest() throws InterruptedException {

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
        //login to the website
        LoginPage2 lp = new LoginPage2(driver);
        lp.loginorgangeHRM("Admin","admin123");

        Thread.sleep(2000);
        //validation
        boolean loginscucess = driver.getCurrentUrl().contains("dashboard");
        Assert.assertTrue(loginscucess);
    }

    @AfterTest
    public void teardown() {
        driver.quit();
    }

}
