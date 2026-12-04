package stepDefinitation;

import Pages.P01_Register;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class TC01_Register {
    public static WebDriver driver;
    P01_Register Register = new P01_Register();

    @BeforeMethod
    public void openBrowser() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
        driver.navigate().to("https://www.automationexercise.com/");
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.automationexercise.com/");

    }

    @Test(priority = 0)
    public void registerUser() {


        Register.signUpLoginButton().click();
        Register.signUpName().sendKeys("atefff");
        Register.signUpEmail().sendKeys("ateff23@gmail.com");
        Register.button().click();
        Register.gender().click();
        Register.password().sendKeys("fosdo2a");
        WebElement days = Register.days();
        WebElement months = Register.months();
        WebElement years = Register.year();

        Select selectdays = new Select(days);
        selectdays.selectByIndex(1);
        Select selectmonths = new Select(months);
        selectmonths.selectByValue("11");
        Select selectyears = new Select(years);
        selectyears.selectByVisibleText("2005");

        Register.newsletterButton().click();
        Register.option().click();
        Register.firstName().sendKeys("haidyyy");
        Register.lastName().sendKeys("youssef");
        Register.address().sendKeys("sjkajks,sjaks,212");
        Register.country().sendKeys("India");
        Register.state().sendKeys("India");
        Register.city().sendKeys("october");
        Register.zipCode().sendKeys("2342");
        Register.mobileNumber().sendKeys("239829382");
        Register.createAccButton().click();

    }

    @Test(priority = 1)
    public void registerWithExistingEmail() {
        //TC5
        Register.signUpLoginButton().click();
        Register.signUpName().sendKeys("atefff");
        Register.signUpEmail().sendKeys("ateff23@gmail.com");
        Register.signUpButton().click();
        String errorMsg = Register.errorMessage().getText();
        Assert.assertEquals(errorMsg, "Email Address already exist!");


    }

    @AfterMethod
    public void closeBrowser() throws InterruptedException {
        Thread.sleep(4000);
        driver.quit();

    }

}
