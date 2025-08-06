package com.kohls.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PaymentPage {
    WebDriver driver;

    public PaymentPage(WebDriver driver) {
        this.driver = driver;
    }

    private By cardNumber = By.id("card-number");
    private By expiry = By.id("expiry-date");
    private By cvv = By.id("cvv");
    private By payBtn = By.id("pay-now");

    public void enterPayment(String card, String exp, String cvvVal) {
        driver.findElement(cardNumber).sendKeys(card);
        driver.findElement(expiry).sendKeys(exp);
        driver.findElement(cvv).sendKeys(cvvVal);
        driver.findElement(payBtn).click();
    }
}
