package com.kohls.automation.tests;

import com.kohls.automation.base.BaseTest;
import com.kohls.automation.pages.CheckoutPage;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {
    @Test
    public void checkoutTest() {
        CheckoutPage cp = new CheckoutPage(driver);
        cp.proceedToCheckout();
    }
}

