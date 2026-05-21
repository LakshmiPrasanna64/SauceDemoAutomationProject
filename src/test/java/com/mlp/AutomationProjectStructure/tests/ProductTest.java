package com.mlp.AutomationProjectStructure.tests;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.mlp.AutomationProjectStructure.base.BaseTest;
import com.mlp.AutomationProjectStructure.pages.LoginPage;
import com.mlp.AutomationProjectStructure.pages.ProductPage;
import com.mlp.AutomationProjectStructure.utils.ExcelReader;

public class ProductTest extends BaseTest {

    private static final Logger logger =
            LogManager.getLogger(ProductTest.class);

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

    public void verifyProductPage(
            String username,
            String password) {

        logger.info(
                "Product Test Started");

        LoginPage loginPage =
                new LoginPage(driver);

        ProductPage productPage =
                loginPage.login(
                        username,
                        password);

        Assert.assertEquals(
                loginPage.getProductsTitle(),
                "Products");

        Assert.assertTrue(
                productPage.areProductsDisplayed());

        Assert.assertTrue(
                productPage.arePricesDisplayed());

        Assert.assertEquals(
                productPage.getProductsCount(),
                productPage.getPricesCount());

        productPage.resetAppState();

        productPage.addProductsToCart();

        Assert.assertEquals(
                productPage.getCartCount(),
                "2");

        Assert.assertTrue(
                productPage.areButtonsChangedToRemove());

        logger.info(
                "Product Test Completed");
    }
}