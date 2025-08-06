package com.kohls.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WishlistPage {
    WebDriver driver;

    public WishlistPage(WebDriver driver) {
        this.driver = driver;
    }

    private By addToWishlist = By.xpath("//button[contains(text(),'Add to Wishlist')]");
    private By viewWishlist = By.id("wishlist");

    public void addItemToWishlist() {
        driver.findElement(addToWishlist).click();
        driver.findElement(viewWishlist).click();
    }
}
