package com.epam.finaltask.pages;

import com.epam.finaltask.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class ProductsPage extends BasePage {

    @FindBy(className = "inventory_item")
    private List<WebElement> products;

    @FindBy(className = "shopping_cart_link")
    private WebElement shoppingCart;

    public void addProductToCart(String productName) {

        for (WebElement product : products) {

            String currentProduct = product.findElement(By.className("inventory_item_name")).getText();

            if (currentProduct.equals(productName)) {

                WebElement addButton = product.findElement(By.tagName("button"));

                WaitUtils.waitForClickable(addButton);

                addButton.click();

                return;
            }
        }

        throw new RuntimeException("Product not found: " + productName);
    }

    public double getProductPrice(String productName) {

        for (WebElement product : products) {

            String currentProduct = product.findElement(By.className("inventory_item_name")).getText();

            if (currentProduct.equals(productName)) {

                String price = product.findElement(By.className("inventory_item_price"))
                        .getText()
                        .replace("$", "");

                return Double.parseDouble(price);
            }
        }

        throw new RuntimeException("Price not found for product: " + productName);
    }

    public void openShoppingCart() {
        WaitUtils.waitForClickable(shoppingCart);
        shoppingCart.click();
    }
}