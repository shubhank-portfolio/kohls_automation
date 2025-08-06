package com.kohls.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductSearchPage {
    WebDriver driver;

    public ProductSearchPage(WebDriver driver) {
        this.driver = driver;
    }

    private By searchBox = By.id("search");
    private By searchBtn = By.xpath("//button[@type='submit']");

    public void searchProduct(String keyword) {
        driver.findElement(searchBox).sendKeys(keyword);
        driver.findElement(searchBtn).click();
    }
}
