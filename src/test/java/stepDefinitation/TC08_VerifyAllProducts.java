package stepDefinitation;

import Pages.P08_VerifyAllProducts;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class TC08_VerifyAllProducts {

    public static WebDriver driver;
    P08_VerifyAllProducts productsObj = new P08_VerifyAllProducts();


    @BeforeMethod
    public void openBrowser() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
        driver.navigate().to("https://www.automationexercise.com/");
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.automationexercise.com/");

    }


    @Test
    public void verifyProducts() {

        productsObj.products().click();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.automationexercise.com/products");
        productsObj.productsDetails().click();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.automationexercise.com/product_details/1");
        String productName = productsObj.pName().getText();
        Assert.assertEquals(productName, "Blue Top");
        String category = productsObj.category().getText();
        Assert.assertEquals(category, "Category: Women > Tops");
        String price = productsObj.Price().getText();
        Assert.assertEquals(price, "Rs. 500");
        String availability = productsObj.Availability().getText();
        Assert.assertEquals(availability, "Availability:");
        String condition = productsObj.Condition().getText();
        Assert.assertEquals(condition, "Condition:");
        String brand = productsObj.Brand().getText();
        Assert.assertEquals(brand, "Brand:");


    }

    @AfterMethod
    public void closeBrowser() throws InterruptedException {
        Thread.sleep(1000);
        driver.quit();

    }



}
