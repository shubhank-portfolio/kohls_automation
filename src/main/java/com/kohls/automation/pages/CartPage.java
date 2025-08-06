package com.kohls.automation.pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    private By addToCartBtn = By.xpath("//button[contains(text(),'Add to Cart')]");
    private By viewCartBtn = By.id("view-cart");

    public void addItemToCart() {
        driver.findElement(addToCartBtn).click();
        driver.findElement(viewCartBtn).click();
    }
}
