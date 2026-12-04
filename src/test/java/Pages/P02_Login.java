package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static stepDefinitation.TC02_Login.driver;

public class P02_Login {
    public WebElement signUpLoginButton() {
        return driver.findElement(By.className("fa-lock"));

    }

    public WebElement loginText() {

        return driver.findElement(By.xpath("//h2[text()=\"Login to your account\"]"));
    }

    public WebElement loginEmail() {

        return driver.findElement(By.cssSelector("input[data-qa=\"login-email\"]"));

    }

    public WebElement loginPassword() {


        return driver.findElement(By.cssSelector("input[data-qa=\"login-password\"]"));
    }

    public WebElement pressButton() {

        return driver.findElement(By.cssSelector("button[data-qa=\"login-button\"]"));

    }

}

