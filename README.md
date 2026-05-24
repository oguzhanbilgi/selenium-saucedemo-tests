# SauceDemo Login Test Automation

UI test automation for the [SauceDemo](https://www.saucedemo.com) login page,
built with Selenium WebDriver and TestNG (Java).

## Test Coverage

| ID | Scenario | Expected Result |
|----|----------|-----------------|
| TC01 | Login with valid credentials | Redirects to inventory page |
| TC02 | Login with invalid password | Shows "...do not match..." error |
| TC03 | Login with empty fields | Shows "Username is required" error |

## Tech Stack
- Java 17
- Selenium WebDriver 4.21.0
- TestNG 7.10.2
- Maven

## How to Run
```
mvn test
```