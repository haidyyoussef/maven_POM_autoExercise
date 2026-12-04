package stepDefinitation;

import Pages.P10_VerifySubscription;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class TC10_VerfiySubscription {
    public static WebDriver driver;
    P10_VerifySubscription VP = new P10_VerifySubscription();
    @BeforeMethod
    public void openBrowser() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
        driver.navigate().to("https://www.automationexercise.com/");
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.automationexercise.com/");

    }


    @Test
    public void subscription()  {

        Actions actions = new Actions(driver);
        actions.scrollToElement(VP.subscriptionWord()).perform();
        String sub = VP.subscriptionText().getText();
        Assert.assertEquals(sub, "SUBSCRIPTION");
        VP.subscriptionEmail().sendKeys("haidyoussef2@gmail.com", Keys.ENTER);
        String successmessage= VP.successMessage().getText();
        Assert.assertEquals(successmessage, "You have been successfully subscribed!");


    }

    @AfterMethod
    public void closeBrowser() throws InterruptedException {
        Thread.sleep(5000);
         driver.quit();

    }



}
