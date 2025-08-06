package com.kohls.automation.tests;

import com.kohls.automation.base.BaseTest;
import com.kohls.automation.pages.CartPage;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {
    @Test
    public void cartTest() throws Exception {
        CartPage cp = new CartPage(driver);
        cp.addItemToCart();
    }
}

