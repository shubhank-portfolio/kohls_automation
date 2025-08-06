package com.kohls.automation.tests;

import com.kohls.automation.base.BaseTest;
import com.kohls.automation.pages.ProductSearchPage;
import com.kohls.automation.utils.ExcelUtils;
import org.testng.annotations.Test;

public class ProductSearchTest extends BaseTest {
    @Test
    public void searchProductTest() throws Exception {
        String keyword = ExcelUtils.getCellData("Search", 1, 0);
        ProductSearchPage ps = new ProductSearchPage(driver);
        ps.searchProduct(keyword);
    }
}

