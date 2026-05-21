package com.mlp.AutomationProjectStructure.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.mlp.AutomationProjectStructure.utils.WaitUtils;

public class ProductPage {

    private WebDriver driver;

    @FindBy(id = "add-to-cart-sauce-labs-onesie")
    private WebElement product1CartBtn;

    @FindBy(id = "add-to-cart-sauce-labs-bolt-t-shirt")
    private WebElement product2CartBtn;

    @FindBy(className = "shopping_cart_badge")
    private WebElement cartCount;

    @FindBy(className = "inventory_item_name")
    private List<WebElement> productNames;

    @FindBy(className = "inventory_item_price")
    private List<WebElement> productPrices;

    @FindBy(className = "btn_inventory")
    private List<WebElement> addToCartButtons;

    @FindBy(id = "shopping_cart_container")
    private WebElement cartIcon;

    @FindBy(id = "react-burger-menu-btn")
    private WebElement menuBtn;

    @FindBy(id = "reset_sidebar_link")
    private WebElement resetAppStateBtn;

    @FindBy(id = "react-burger-cross-btn")
    private WebElement closeMenuBtn;

    @FindBy(xpath = "//button[text()='Remove']")
    private List<WebElement> removeButtons;

    public ProductPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

    public void resetAppState() {

        WaitUtils.waitForVisible(driver,
                menuBtn, 10);

        menuBtn.click();

        WaitUtils.waitForVisible(driver,
                resetAppStateBtn, 10);

        resetAppStateBtn.click();

        WaitUtils.waitForVisible(driver,
                closeMenuBtn, 10);

        closeMenuBtn.click();
    }

    public void removeExistingProducts() {

        for(WebElement removeButton : removeButtons) {

            removeButton.click();
        }
    }

    public boolean areProductsDisplayed() {

        return productNames.size() > 0;
    }

    public boolean arePricesDisplayed() {

        return productPrices.size() > 0;
    }

    public int getProductsCount() {

        return productNames.size();
    }

    public int getPricesCount() {

        return productPrices.size();
    }

    public void addProductsToCart() {

        removeExistingProducts();

        WaitUtils.waitForVisible(driver,
                product1CartBtn, 10);

        product1CartBtn.click();

        WaitUtils.waitForVisible(driver,
                product2CartBtn, 10);

        product2CartBtn.click();
    }

    public String getCartCount() {

        return cartCount.getText();
    }

    public boolean areButtonsChangedToRemove() {

        int removeCount = 0;

        for(WebElement button : addToCartButtons) {

            if(button.getText()
                    .equalsIgnoreCase("Remove")) {

                removeCount++;
            }
        }

        return removeCount >= 2;
    }

    public CartPage clickCart() {

        cartIcon.click();

        return new CartPage(driver);
    }
}