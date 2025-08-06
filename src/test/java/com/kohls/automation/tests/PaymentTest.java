package com.kohls.automation.tests;

import com.kohls.automation.base.BaseTest;
import com.kohls.automation.pages.PaymentPage;
import com.kohls.automation.utils.ExcelUtils;
import org.testng.annotations.Test;

public class PaymentTest extends BaseTest {
    @Test
    public void paymentTest() throws Exception {
        String card = ExcelUtils.getCellData("Payment", 1, 0);
        String exp = ExcelUtils.getCellData("Payment", 1, 1);
        String cvv = ExcelUtils.getCellData("Payment", 1, 2);

        PaymentPage pp = new PaymentPage(driver);
        pp.enterPayment(card, exp, cvv);
    }
}
