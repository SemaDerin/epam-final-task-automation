package com.epam.finaltask.pages;

import com.epam.finaltask.utils.WaitUtils;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutCompletePage extends BasePage {

    @FindBy(className = "complete-header")
    private WebElement successMessage;

    @FindBy(id = "back-to-products")
    private WebElement backHomeButton;


    public String getSuccessMessage() {
        WaitUtils.waitForVisibility(successMessage);
        return successMessage.getText();
    }


    public boolean isOrderCompleted() {
        return getSuccessMessage().equals("Thank you for your order!");
    }


    public void clickBackHome() {
        WaitUtils.waitForClickable(backHomeButton);
        backHomeButton.click();
    }
}