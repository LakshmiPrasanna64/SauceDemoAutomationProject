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

public class LoginTest extends BaseTest {

    private static final Logger logger =
            LogManager.getLogger(LoginTest.class);

    @DataProvider(name = "loginData")
    public Object[][] getData() {

        logger.info("Reading Login Test Data From Excel");

        return ExcelReader.getExcelData(
                "LoginData.xlsx",
                "Login Test Data");
    }

    @Test(dataProvider = "loginData")
    public void verifyLogin(String username,
                            String password,
                            String expectedResult) {

        logger.info("====================================");
        logger.info("Login Test Started For User : " + username);

        LoginPage loginPage = new LoginPage(driver);

        logger.info("Entering Username");
        logger.info("Entering Password");
        logger.info("Clicking Login Button");

        ProductPage productPage =
                loginPage.login(username, password);

        if (expectedResult.equalsIgnoreCase("valid")) {

            logger.info("Valid User Login Expected");

            Assert.assertEquals(
                    loginPage.getProductsTitle(),
                    "Products");

            logger.info(
                    "Login Successful For User : " + username);

        } else {

            logger.info("Invalid User Login Expected");

            Assert.assertTrue(
                    loginPage.getErrorMessage()
                            .contains("Epic sadface"));

            logger.error(
                    "Invalid Login Verified For User : " + username);
        }

        logger.info(
                "Login Test Completed For User : " + username);

        logger.info("====================================");
    }
}