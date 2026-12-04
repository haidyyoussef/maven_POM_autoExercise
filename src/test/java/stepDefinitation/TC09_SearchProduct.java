package stepDefinitation;

import Pages.P09_SearchProduct;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class TC09_SearchProduct {


    public static WebDriver driver;
    P09_SearchProduct SP = new P09_SearchProduct();
    @BeforeMethod
    public void openBrowser() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
        driver.navigate().to("https://www.automationexercise.com/");
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.automationexercise.com/");

    }

    @Test
    public void searchProduct() {
        SP.products().click();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.automationexercise.com/products");
        SP.searchProduct().sendKeys("Top");
        SP.submitButton().click();
        String searched = SP.searchedWord().getText();
        Assert.assertEquals(searched, "SEARCHED PRODUCTS");
        List<WebElement> products = SP.allProducts();
        for (WebElement product : products) {
            Assert.assertTrue(product.isDisplayed(), "\"Product is not visible\""

            );
        }


    }

    @AfterMethod
    public void closeBrowser() throws InterruptedException {
        Thread.sleep(5000);
        driver.quit();

    }



}
