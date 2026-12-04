package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

import static stepDefinitation.TC09_SearchProduct.driver;

public class P09_SearchProduct {

    public WebElement products() {

        return driver.findElement(By.xpath("//a[@href=\"/products\"]"));
    }

    public WebElement searchProduct() {
        return driver.findElement(By.xpath("//input[@id=\"search_product\"]"));
    }

    public WebElement submitButton() {
        return driver.findElement(By.xpath("//button[@id=\"submit_search\"]"));
    }

    public WebElement searchedWord() {
        return driver.findElement(By.xpath("//h2[@class=\"title text-center\"]"));
    }

    public List<WebElement> allProducts() {
        return driver.findElements(By.className("product-image-wrapper"));
    }


}
