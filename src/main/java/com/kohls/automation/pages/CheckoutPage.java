package com.kohls.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {
    WebDriver driver;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    private By checkoutBtn = By.id("checkout");

    public void proceedToCheckout() {
        driver.findElement(checkoutBtn).click();
    }
}
