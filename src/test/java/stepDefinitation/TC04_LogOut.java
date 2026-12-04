package stepDefinitation;

import Pages.P04_LogOut;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class TC04_LogOut {
   public static WebDriver driver;
    P04_LogOut logOutObject = new P04_LogOut();

    @BeforeMethod
    public void openBrowser() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
        driver.navigate().to("https://www.automationexercise.com/");

    }

    @Test
    public void logOut() {
        logOutObject.signUpLoginButton().click();
        logOutObject.LoginEmail().sendKeys("haidy23@gmail.com");
        logOutObject.LoginPassword().sendKeys("leo3884");
        logOutObject.LoginButton().click();
        logOutObject.LogOutButton().click();

    }
    @AfterMethod
    public void closeBrowser() throws InterruptedException {
        Thread.sleep(3000);
        driver.quit();


    }



}
