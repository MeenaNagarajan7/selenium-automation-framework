\# Selenium Automation Framework



\## Overview

This project is a UI automation framework developed using Selenium WebDriver, Java, and TestNG. 

The framework follows the Page Object Model (POM) design pattern and includes reusable components to build maintainable and scalable UI automation tests.

It is designed to support maintainable, readable, and scalable automation testing.



\## Tech Stack



\- Java

\- Selenium WebDriver

\- TestNG

\- Maven

\- Page Object Model (POM)

\- Apache POI (Excel Data-Driven Testing)

\- Extent Reports

\- Git/GitHub



\## Framework Features



\- Page Object Model (POM) implementation

\- Reusable WebDriver wait utilities

\- Configuration management using config.properties

\- Data-driven testing using Excel and TestNG DataProvider

\- TestNG listeners

\- Automatic screenshot capture on test failure

\- Extent HTML reporting

\- Reusable popup handling utilities

\- Maven-based test execution



\## Project Structure



qa-automation-framework

│

├── src

│   ├── main

│   │   ├── java

│   │   │   └── com.meena.automation

│   │   │       ├── pages                      # Page Object classes

│   │   │       └── utils                      # Reusable utilities

│   │   │

│   │   └── resources

│   │       ├── config

│   │       ├── log4j2.xml

│   │       └── TestData.xlsx

│   │

│   └── test

│       ├── java

│       │   └── com.meena.automation.test

│       │       ├── base                       # WebDriver setup

│       │       ├── listeners                  # TestNG listeners \& reporting

│       │       └── ui                         # Test classes

│       │           ├── LoginTest.java

│       │           ├── RegistrationTest.java

│       │           ├── SearchProductTest.java

│       │           ├── CartTest.java

│       │           ├── CheckoutTest.java

│       │           └── PaymentTest.java

│       │

│       └── resources

│

├── reports

├── screenshots

├── pom.xml

├── testng.xml

├── .gitignore

└── README.md





\## Test Coverage



The framework includes automated UI test cases for:

\- User Registration

\- Login functionality

\- Product search

\- Add to cart

\- Checkout process

\- Order placement



\## How to Execute Tests



&#x20; Prerequisites

\- Java installed

\- Maven installed

\- Chrome browser installed



&#x20; Run Tests

&#x20; 1. Clone the repository

&#x20; 2. Update the required values in 'config.properties'

&#x20; 3. Execute the TestNG suite: 'Right click testng.xml' → Run As → TestNG Suite

&#x20;    Or

&#x20;    using Maven: 'mvn test'



\## Reports



After execution:

\- Extent HTML report : reports/AutomationReport.html

\- Screenshots for failed test cases : screenshots/





\## Author



Meena Nagarajan

