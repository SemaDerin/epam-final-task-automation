package com.epam.finaltask.driver;

import com.epam.finaltask.utils.ConfigReader;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;
import java.util.Map;


public final class DriverFactory {


    private DriverFactory() {
    }


    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();


    /**
     * Initialize browser from config.properties
     */
    public static void initDriver() {

        String browser = ConfigReader
                .get("browser")
                .toLowerCase();

        initDriver(browser);

    }



    /**
     * Initialize browser
     */
    public static void initDriver(String browser) {


        browser = browser.toLowerCase();


        switch (browser) {


            case "chrome":

                WebDriverManager.chromedriver().setup();


                ChromeOptions chromeOptions = new ChromeOptions();


                chromeOptions.addArguments(
                        "--start-maximized",
                        "--disable-notifications",
                        "--disable-popup-blocking",
                        "--disable-save-password-bubble",
                        "--disable-features=PasswordManagerOnboarding",
                        "--disable-features=PasswordLeakDetection",
                        "--disable-features=PasswordManagerRedesign",
                        "--incognito"
                );


                chromeOptions.setExperimentalOption(
                        "prefs",
                        Map.of(
                                "credentials_enable_service", false,
                                "credentials_enable_autosave", false,
                                "profile.password_manager_enabled", false,
                                "profile.password_manager_leak_detection", false,
                                "profile.default_content_setting_values.notifications", 2
                        )
                );


                chromeOptions.setExperimentalOption(
                        "excludeSwitches",
                        new String[]{
                                "enable-automation"
                        }
                );


                driver.set(
                        new ChromeDriver(chromeOptions)
                );


                break;



            case "firefox":

                WebDriverManager.firefoxdriver().setup();


                FirefoxOptions firefoxOptions = new FirefoxOptions();


                driver.set(
                        new FirefoxDriver(firefoxOptions)
                );


                getDriver()
                        .manage()
                        .window()
                        .maximize();


                break;



            default:

                throw new IllegalArgumentException(
                        "Unsupported browser: " + browser
                );

        }



        getDriver()
                .manage()
                .deleteAllCookies();



        getDriver()
                .manage()
                .timeouts()
                .implicitlyWait(
                        Duration.ofSeconds(
                                Long.parseLong(
                                        ConfigReader.get("implicitWait")
                                )
                        )
                );

    }



    public static WebDriver getDriver() {

        return driver.get();

    }



    public static void quitDriver() {


        if (driver.get() != null) {


            driver.get().quit();


            driver.remove();

        }

    }

}