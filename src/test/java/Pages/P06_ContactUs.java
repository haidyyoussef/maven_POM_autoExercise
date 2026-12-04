package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static stepDefinitation.TC06_ContactUs.driver;

public class P06_ContactUs {

    public WebElement contactUsPress() {
        return driver.findElement(By.xpath("//a[@href=\"/contact_us\"]"));

    }

    public WebElement name() {

        return driver.findElement(By.xpath("//input[@data-qa=\"name\"]"));

    }

    public WebElement contactUsEmail() {

        return driver.findElement(By.xpath("//div[@class=\"form-group col-md-6\"] //input[@data-qa=\"email\"]"));

    }

    public WebElement subject() {


        return driver.findElement(By.xpath("//input[@data-qa=\"subject\"]"));


    }

    public WebElement message() {

        return driver.findElement(By.xpath("//textarea[@data-qa=\"message\"]"));
    }

    public WebElement submitButton() {

        return driver.findElement(By.xpath("//input[@data-qa=\"submit-button\"]"));

    }

    public WebElement home() {

        return driver.findElement(By.xpath("//i[@class=\"fa fa-angle-double-left\"]"));
    }

}
