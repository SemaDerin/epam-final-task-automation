package com.epam.finaltask.steps;

import com.epam.finaltask.pages.*;
import io.cucumber.java.en.*;
import org.testng.Assert;


public class CheckoutSteps {


    private LoginPage loginPage;
    private ProductsPage productsPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;
    private CheckoutOverviewPage checkoutOverviewPage;
    private CheckoutCompletePage checkoutCompletePage;


    private final String PRODUCT_NAME = "Sauce Labs Backpack";


    public CheckoutSteps() {

        loginPage = new LoginPage();
        productsPage = new ProductsPage();
        cartPage = new CartPage();
        checkoutPage = new CheckoutPage();
        checkoutOverviewPage = new CheckoutOverviewPage();
        checkoutCompletePage = new CheckoutCompletePage();

    }


    @Given("user is logged into the application")
    public void userIsLoggedIntoTheApplication() {


        loginPage.login(
                "standard_user",
                "secret_sauce"
        );

    }


    @When("user adds a product to the cart")
    public void userAddsAProductToTheCart() {


        productsPage.addProductToCart(PRODUCT_NAME);

    }


    @When("user opens the cart page")
    public void userOpensTheCartPage() {


        productsPage.openShoppingCart();

    }


    @Then("product should be displayed in the cart")
    public void productShouldBeDisplayedInTheCart() {


        Assert.assertTrue(
                cartPage.isProductDisplayed(PRODUCT_NAME),
                "Product is not displayed in cart"
        );

    }


    @When("user proceeds to checkout")
    public void userProceedsToCheckout() {


        cartPage.clickCheckout();

    }


    @When("user enters checkout information")
    public void userEntersCheckoutInformation() {


        checkoutPage.fillCheckoutInformation(
                "Sema",
                "Derin",
                "06000"
        );

    }


    @When("user completes the order")
    public void userCompletesTheOrder() {


        checkoutOverviewPage.clickFinish();

    }


    @Then("order should be completed successfully")
    public void orderShouldBeCompletedSuccessfully() {


        Assert.assertTrue(
                checkoutCompletePage.isOrderCompleted(),
                "Order was not completed successfully"
        );

    }

}