# EPAM Final Task - Selenium Automation Framework

## Overview

This project is an automated UI testing framework developed as part of the EPAM Final Task.

The framework is designed to automate the checkout process of the SauceDemo web application using modern test automation practices.

The project follows the **Page Object Model (POM)** design pattern and uses **BDD approach with Cucumber** for readable and maintainable test scenarios.

---

## Technologies & Tools

- Java 17
- Selenium WebDriver 4
- Maven
- TestNG
- Cucumber BDD
- WebDriverManager
- Page Object Model (POM)
- Allure Reporting
- Git

---

## Project Structure
EPAMFINALTASK
│
├── src
│ │
│ ├── main
│ │ └── java
│ │ └── com.epam.finaltask
│ │ │
│ │ ├── driver
│ │ │ └── DriverFactory
│ │ │
│ │ ├── pages
│ │ │ ├── LoginPage
│ │ │ ├── ProductsPage
│ │ │ ├── CartPage
│ │ │ ├── CheckoutPage
│ │ │ ├── CheckoutOverviewPage
│ │ │ └── CheckoutCompletePage
│ │ │
│ │ └── utils
│ │ ├── ConfigReader
│ │ ├── WaitUtils
│ │ └── ScreenshotUtils
│ │
│ └── test
│ │
│ ├── java
│ │ └── com.epam.finaltask
│ │ │
│ │ ├── runners
│ │ ├── steps
│ │ └── hooks
│ │
│ └── resources
│ └── features
│ └── checkout.feature
│
├── pom.xml
└── README.md


---

## Design Pattern

### Page Object Model (POM)

The framework uses the Page Object Model pattern to separate:

- Page locators
- Page actions
- Test scenarios

Benefits:

- Better maintainability
- Code reusability
- Cleaner test structure
- Easier debugging

---

## Automated Scenario

The implemented test scenario covers:

### Successful checkout with a product

Test flow:

1. Open SauceDemo application
2. Login with valid credentials
3. Add product to cart
4. Navigate to cart
5. Proceed to checkout
6. Fill checkout information
7. Verify order overview details
8. Complete purchase
9. Verify successful order completion

---

## Configuration

Browser and timeout settings are managed through configuration files.


Example configuration:

`properties
browser=chrome
implicitWait=10
url=https://www.saucedemo.com/

Running Tests
Run tests with default browser
mvn clean test

Run tests with Chrome
mvn clean test -Dbrowser=chrome
Run tests with Firefox
mvn clean test -Dbrowser=firefox

Test Reports
Cucumber Report

After execution:

target/cucumber-report/cucumber.html
Allure Report

Generate Allure report:

allure serve target/allure-results


Utilities

The framework contains reusable utilities:

DriverFactory

Responsible for:

WebDriver initialization
Browser management
ThreadLocal driver handling
WaitUtils

Provides explicit waits for:

Element visibility
Element clickability
ScreenshotUtils

Provides screenshot support for failed scenarios.

Dependencies Management

All dependencies are managed with Maven.

Main dependencies:

Selenium Java
TestNG
Cucumber
Allure
WebDriverManager

Author

Sema Derin

EPAM Automated Testing Final Task