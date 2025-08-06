package com.kohls.automation.pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {
    WebDriver driver;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    private By firstName = By.id("firstName");
    private By lastName = By.id("lastName");
    private By email = By.id("emailAddress");
    private By password = By.id("password");
    private By registerButton = By.id("createAccount");

    public void register(String fName, String lName, String emailVal, String pwd) {
        driver.findElement(firstName).sendKeys(fName);
        driver.findElement(lastName).sendKeys(lName);
        driver.findElement(email).sendKeys(emailVal);
        driver.findElement(password).sendKeys(pwd);
        driver.findElement(registerButton).click();
    }
}
