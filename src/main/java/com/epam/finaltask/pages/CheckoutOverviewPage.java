package com.epam.finaltask.pages;

import com.epam.finaltask.utils.WaitUtils;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutOverviewPage extends BasePage {

    @FindBy(className = "summary_subtotal_label")
    private WebElement itemTotalLabel;

    @FindBy(className = "summary_tax_label")
    private WebElement taxLabel;

    @FindBy(className = "summary_total_label")
    private WebElement totalLabel;

    @FindBy(id = "finish")
    private WebElement finishButton;


    public double getItemTotal() {

        WaitUtils.waitForVisibility(itemTotalLabel);

        String text = itemTotalLabel.getText();

        return Double.parseDouble(
                text.replace("Item total: $", "")
        );
    }


    public double getTax() {

        String text = taxLabel.getText();

        return Double.parseDouble(
                text.replace("Tax: $", "")
        );
    }


    public double getTotal() {

        String text = totalLabel.getText();

        return Double.parseDouble(
                text.replace("Total: $", "")
        );
    }


    public void clickFinish() {

        WaitUtils.waitForClickable(finishButton);

        finishButton.click();
    }

}