package com.epam.finaltask.hooks;

import com.epam.finaltask.driver.DriverFactory;
import com.epam.finaltask.utils.ConfigReader;
import com.epam.finaltask.utils.ScreenshotUtils;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;


public class Hooks {


    @Before
    public void setUp(){

        DriverFactory.initDriver();

        DriverFactory.getDriver()
                .get(ConfigReader.get("url"));

    }


    @After
    public void tearDown(Scenario scenario){


        if(scenario.isFailed()){

            ScreenshotUtils.takeScreenshot();

        }


        DriverFactory.quitDriver();

    }

}