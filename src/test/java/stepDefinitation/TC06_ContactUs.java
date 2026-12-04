package stepDefinitation;

import Pages.P06_ContactUs;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class TC06_ContactUs {

    public static WebDriver driver;

    P06_ContactUs contactObject = new P06_ContactUs();

    @BeforeMethod
    public void openBrowser() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
        driver.navigate().to("https://www.automationexercise.com/");
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.automationexercise.com/");

    }

    @Test
    public void contactUs() throws InterruptedException {
        contactObject.contactUsPress().click();
        contactObject.name().sendKeys("haidy");
        contactObject.contactUsEmail().sendKeys("haidy23@gmail.com");
        contactObject.subject().sendKeys("Delayed Order");
        contactObject.message().sendKeys("he estimated delivery date was 1/11, and I have yet to receive my package or any shipping updates.");
        // driver.findElement(By.xpath("//input[@class=\"form-control\" and @name=\"upload_file\"]")).sendKeys("\"C:\\Users\\Administrator\\Pictures\\abstract-102-background-wallpaper-gradient_792836-192042.jpg\"");
        contactObject.submitButton().click();
        Thread.sleep(3000);
        Alert alert = driver.switchTo().alert();
        alert.accept();
        contactObject.home().click();

    }

    @AfterMethod
    public void closeBrowser() throws InterruptedException {
        Thread.sleep(4000);
        driver.quit();

    }



}
