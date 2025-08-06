package com.kohls.automation.tests;

import com.kohls.automation.base.BaseTest;
import com.kohls.automation.pages.WishlistPage;
import org.testng.annotations.Test;

public class WishlistTest extends BaseTest {
    @Test
    public void wishlistTest() {
        WishlistPage wp = new WishlistPage(driver);
        wp.addItemToWishlist();
    }
}

