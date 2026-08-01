package com.epam.finaltask.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;


@CucumberOptions(

        features = "src/test/resources/features",

        glue = {
                "com.epam.finaltask.steps",
                "com.epam.finaltask.hooks"
        },

        plugin = {

                "pretty",

                "html:target/cucumber-report/cucumber.html",

                "json:target/cucumber-report/cucumber.json",

                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"

        },

        monochrome = true,

        publish = false
)


public class TestRunner extends AbstractTestNGCucumberTests {


    @BeforeClass
    @Parameters("browser")
    public void setBrowser(String browser) {


        System.setProperty(
                "browser",
                browser
        );

    }

}