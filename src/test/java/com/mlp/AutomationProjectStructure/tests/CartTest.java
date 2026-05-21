package com.mlp.AutomationProjectStructure.tests;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.mlp.AutomationProjectStructure.base.BaseTest;
import com.mlp.AutomationProjectStructure.pages.CartPage;
import com.mlp.AutomationProjectStructure.pages.LoginPage;
import com.mlp.AutomationProjectStructure.pages.ProductPage;
import com.mlp.AutomationProjectStructure.utils.ExcelReader;

public class CartTest extends BaseTest {

    private static final Logger logger =
            LogManager.getLogger(CartTest.class);

    @DataProvider(name = "standardUser")

    public Object[][] getStandardUser() {

        Object[][] data =
                ExcelReader.getExcelData(
                        "LoginData.xlsx",
                        "Login Test Data");

        for(Object[] row : data) {

            if(row[0].toString()
                    .equalsIgnoreCase(
                            "standard_user")) {

                return new Object[][] {

                    {row[0], row[1]}
                };
            }
        }

        return null;
    }

    @Test(dataProvider = "standardUser")

    public void verifyCartPage(
            String username,
            String password) {

        logger.info(
                "Cart Test Started");

        LoginPage loginPage =
                new LoginPage(driver);

        ProductPage productPage =
                loginPage.login(
                        username,
                        password);

        productPage.resetAppState();

        productPage.addProductsToCart();

        CartPage cartPage =
                productPage.clickCart();

        Assert.assertTrue(
                cartPage.areCartProductsDisplayed());

        Assert.assertTrue(
                cartPage.arePricesDisplayed());

        Assert.assertEquals(
                cartPage.getCartProductsCount(),
                2);

        Assert.assertEquals(
                cartPage.getQuantitiesCount(),
                2);

        logger.info(
                "Cart Test Completed");
    }
}