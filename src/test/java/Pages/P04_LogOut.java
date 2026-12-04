package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static stepDefinitation.TC04_LogOut.driver;

public class P04_LogOut {

    public WebElement signUpLoginButton() {

        return driver.findElement(By.xpath("//a[@href=\"/login\"]"));
    }

    public WebElement LoginEmail() {

        return driver.findElement(By.xpath("//input[@data-qa=\"login-email\"]"));
    }

    public WebElement LoginPassword() {

        return driver.findElement(By.xpath("//input[@data-qa=\"login-password\"]"));
    }

    public WebElement LoginButton() {

        return driver.findElement(By.xpath("//button[@data-qa=\"login-button\"]"));

    }

    public WebElement LogOutButton() {

        return driver.findElement(By.xpath("//a[@href=\"/logout\"]"));

    }

}
