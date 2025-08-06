package com.kohls.automation.tests;

import com.kohls.automation.base.BaseTest;
import com.kohls.automation.pages.LoginPage;
import com.kohls.automation.utils.ExcelUtils;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() throws Exception {
        return ExcelUtils.getSheetData("Login");
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String email, String password) {
        LoginPage lp = new LoginPage(driver);
        lp.login(email, password);
        Assert.assertTrue(driver.getTitle().contains("Account"), "Login failed");
    }
}

