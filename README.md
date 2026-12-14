# Booking.com – Selenium Test Automation Framework

## Project Overview

A web UI test automation framework developed using Selenium WebDriver, Java, Cucumber and TestNG to demonstrate automated testing of Booking.com workflows.

The project focuses on maintainability, reusability, data-driven testing and automated test reporting.

## Technology Stack

- Java
- Selenium WebDriver
- Cucumber (BDD)
- TestNG
- Maven
- Apache POI
- Extent Reports
- Log4j2
- Git and GitHub

## Framework Features

- Page Object Model (POM)
- PageFactory implementation
- Behaviour-Driven Development using Gherkin
- Excel-based data-driven testing
- Reusable WebDriver utility methods
- Explicit and implicit waits
- Dynamic web element handling
- Multiple browser window handling
- Properties-based configuration
- Cucumber Hooks
- Failed scenario screenshot capture
- Failed scenario rerun functionality
- Automated HTML test reporting
- Execution logging

## Automated Test Scenarios

- Login workflow
- Destination search
- Check-in and check-out date selection
- Guest and room occupancy selection
- Hotel search and filtering
- Hotel selection
- Budget-based room selection

## Prerequisites

- Java JDK
- Apache Maven
- Google Chrome
- Git

## Test Execution

Compile the framework:

`mvn clean test-compile`

Execute the automation tests:

`mvn clean test -Dtest=TestRunner`

## Test Reports

Extent Reports are generated under:

`test-output/ExtentReport/`

Failed scenario screenshots are stored under:

`test-output-failed/Screenshots/`

## Test Data and Security

The framework uses Excel-based test data and properties-based configuration. My in-active account is used for demonstration purposes.

Authentication scenarios may require valid test credentials and may be affected by external website authentication mechanisms.

## Framework Evolution

The framework is incrementally developed and enhanced from basic Selenium WebDriver automation to a reusable, data-driven BDD framework.

Key improvements include:

- Transition from manually managed browser drivers to WebDriverManager.
- Introduction of Page Object Model and PageFactory.
- Implementation of Excel-based data-driven testing.
- Introduction of dependency injection for shared WebDriver management.
- Integration of logging, Extent Reports and failed scenario screenshots.
- Implementation of parallel execution and failed scenario reruns.

The Git commit history demonstrates the progressive development of these capabilities.

## Disclaimer

This project is developed for educational and portfolio purposes to demonstrate software quality engineering and test automation skills. It is not affiliated with Booking.com.