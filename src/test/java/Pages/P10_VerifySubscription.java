package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static stepDefinitation.TC10_VerfiySubscription.driver;

public class P10_VerifySubscription {

    public WebElement subscriptionWord() {
        return driver.findElement(By.xpath("//h2[text() = 'Subscription']"));
    }

    public WebElement subscriptionText() {
        return driver.findElement(By.xpath("//h2[text() = 'Subscription']"));
    }

    public WebElement subscriptionEmail() {
        return driver.findElement(By.xpath("//input[@id=\"susbscribe_email\"]"));
    }

    public WebElement successMessage() {
        return driver.findElement(By.xpath("//div[@class=\"alert-success alert\"]"));
    }



}
