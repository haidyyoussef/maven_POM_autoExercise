package stepDefinitation;

import Pages.P02_Login;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class TC02_Login {
    public static WebDriver driver;
    P02_Login loginObject = new P02_Login();

    @BeforeTest
    public void openBrowser() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
        driver.navigate().to("https://automationexercise.com/");
        Assert.assertEquals(driver.getCurrentUrl(), "https://automationexercise.com/");

    }

    @Test(priority = 1)
    public void ValidLogin() {
        loginObject.signUpLoginButton().click();


        SoftAssert soft = new SoftAssert();
        soft.assertEquals(driver.getCurrentUrl(), "https://www.automationexercise.com/login");
        soft.assertEquals(loginObject.loginText().getText(), "Login to your ");


        loginObject.loginEmail().sendKeys("asmaa100@gmail.com");
        loginObject.loginPassword().sendKeys("1234");
        loginObject.loginPassword().sendKeys(Keys.ENTER);


        String successLogin = driver.findElement(By.xpath("//a[text()=\" Logged in as \"] ")).getText();
        Assert.assertEquals(successLogin, "Logged in as asmaa");
        Assert.assertTrue(successLogin.contains("Logged in as"));

        soft.assertAll();
    }

    @Test(priority = 2)
    public void invaildLogin() {


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        WebElement signUpLoginButton = loginObject.signUpLoginButton();
        wait.until(ExpectedConditions.elementToBeClickable(signUpLoginButton));

        loginObject.signUpLoginButton().click();
        loginObject.loginEmail().sendKeys("asmaa@gmail.com");
        loginObject.loginPassword().sendKeys("1234");


        loginObject.pressButton().click();
    }

    @AfterTest
    public void quitBrowser() throws InterruptedException {
        Thread.sleep(3000);
        driver.quit();
    }

}
