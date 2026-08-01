package com.epam.finaltask.pages;

import com.epam.finaltask.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class CartPage extends BasePage {

    @FindBy(className = "cart_item")
    private List<WebElement> cartItems;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;


    public boolean isProductDisplayed(String productName) {

        for (WebElement item : cartItems) {

            String currentProduct = item.findElement(By.className("inventory_item_name"))
                    .getText();

            if (currentProduct.equals(productName)) {
                return true;
            }
        }

        return false;
    }


    public int getCartItemCount() {
        return cartItems.size();
    }


    public void clickCheckout() {
        WaitUtils.waitForClickable(checkoutButton);
        checkoutButton.click();
    }

}

