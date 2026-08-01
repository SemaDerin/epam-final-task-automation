package com.epam.finaltask.utils;

import com.epam.finaltask.driver.DriverFactory;
import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class ScreenshotUtils {


    @Attachment(
            value = "Screenshot on failure",
            type = "image/png"
    )
    public static byte[] takeScreenshot() {

        return ((TakesScreenshot) DriverFactory.getDriver())
                .getScreenshotAs(OutputType.BYTES);

    }

}
