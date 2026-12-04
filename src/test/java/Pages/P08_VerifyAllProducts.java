package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static stepDefinitation.TC08_VerifyAllProducts.driver;

public class P08_VerifyAllProducts {

public WebElement products() {

return driver.findElement(By.cssSelector("a[href=\"/products\"]"));
}

public WebElement productsDetails() {

return driver.findElement(By.cssSelector("a[href=\"/product_details/1\"]"));
}

public WebElement pName() {
return  driver.findElement(By.xpath("//h2[text() = \"Blue Top\"]"));
}

public WebElement category() {

return driver.findElement(By.xpath("//p[text() = \"Category: Women > Tops\"]"));
}

public WebElement Price() {

return driver.findElement(By.xpath("//span[text() = \"Rs. 500\"]"));
}

public WebElement Availability() {

return driver.findElement(By.xpath("//b[text() = \"Availability:\"]"));
}

public WebElement Condition() {

 return driver.findElement(By.xpath("//b[text() = \"Condition:\"]"));
}

public WebElement Brand() {

return driver.findElement(By.xpath("//b[text() = \"Brand:\"]"));
}


}
