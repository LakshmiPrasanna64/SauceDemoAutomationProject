package com.mlp.AutomationProjectStructure.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.mlp.AutomationProjectStructure.utils.WaitUtils;

public class CartPage {

    private WebDriver driver;

    @FindBy(className = "inventory_item_name")
    private List<WebElement> cartProducts;

    @FindBy(className = "inventory_item_price")
    private List<WebElement> cartPrices;

    @FindBy(className = "cart_quantity")
    private List<WebElement> quantities;

    public CartPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

    public boolean areCartProductsDisplayed() {

        return cartProducts.size() > 0;
    }

    public boolean arePricesDisplayed() {

        return cartPrices.size() > 0;
    }

    public int getCartProductsCount() {

        return cartProducts.size();
    }

    public int getQuantitiesCount() {

        return quantities.size();
    }
}