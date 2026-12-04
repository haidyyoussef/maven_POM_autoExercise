package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static stepDefinitation.TC01_Register.driver;


public class P01_Register {
    public WebElement signUpLoginButton() {

        return driver.findElement(By.className("fa-lock"));

    }

    public WebElement signUpName() {

        return driver.findElement(By.name("name"));

    }

    public WebElement signUpEmail() {

        return driver.findElement(By.cssSelector("input[data-qa=\"signup-email\"]"));
    }

    public WebElement button() {

        return driver.findElement(By.cssSelector("button[data-qa=\"signup-button\"]"));

    }

    public WebElement gender() {

        return driver.findElement(By.id("id_gender2"));

    }

    public WebElement password() {

        return driver.findElement(By.id("password"));

    }

    public WebElement days() {

        return driver.findElement(By.id("days"));

    }

    public WebElement months() {

        return driver.findElement(By.id("months"));

    }

    public WebElement year() {

        return driver.findElement(By.id("years"));

    }

    public WebElement newsletterButton() {

        return driver.findElement(By.id("newsletter"));
    }

    public WebElement option() {

        return driver.findElement(By.id("optin"));
    }

    public WebElement firstName() {


        return driver.findElement(By.id("first_name"));
    }

    public WebElement lastName() {

        return driver.findElement(By.id("last_name"));
    }

    public WebElement address() {

        return driver.findElement(By.id("address1"));
    }

    public WebElement country() {

        return driver.findElement(By.id("country"));
    }

    public WebElement state() {

        return driver.findElement(By.id("state"));
    }

    public WebElement city() {

        return driver.findElement(By.id("city"));

    }

    public WebElement zipCode() {

        return driver.findElement(By.id("zipcode"));
    }

    public WebElement mobileNumber() {

        return driver.findElement(By.id("mobile_number"));
    }

    public WebElement createAccButton() {

        return driver.findElement(By.xpath("//button[@data-qa=\"create-account\"]"));
    }

    public WebElement loginButton() {

        return driver.findElement(By.cssSelector("a[href=\"/login\"]"));
    }

    public WebElement errorMessage() {

        return driver.findElement(By.xpath("//p[text() = 'Email Address already exist!' ]"));
    }

    public WebElement signUpButton() {


     return driver.findElement(By.xpath("//button[@class=\"btn btn-default\" and @data-qa=\"signup-button\" ] "));
    }


}
