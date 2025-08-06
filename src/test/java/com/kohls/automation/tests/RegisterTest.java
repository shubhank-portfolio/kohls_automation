package com.kohls.automation.tests;

import com.kohls.automation.base.BaseTest;
import com.kohls.automation.pages.RegisterPage;
import com.kohls.automation.utils.ExcelUtils;
import org.testng.annotations.Test;

public class RegisterTest extends BaseTest {
    @Test
    public void registerTest() throws Exception {
        String fname = ExcelUtils.getCellData("Register", 1, 0);
        String lname = ExcelUtils.getCellData("Register", 1, 1);
        String email = ExcelUtils.getCellData("Register", 1, 2);
        String password = ExcelUtils.getCellData("Register", 1, 3);

        RegisterPage rp = new RegisterPage(driver);
        rp.register(fname, lname, email, password);
    }
}



