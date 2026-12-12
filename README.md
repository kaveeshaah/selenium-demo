# Selenium Java Test Automation

UI test automation for [Sauce Demo](https://www.saucedemo.com) built with Selenium WebDriver, TestNG, and the Page Object Model.

## Tech Stack

- Java 27+
- Maven
- Selenium WebDriver 4
- TestNG 7
- IntelliJ IDEA

## Project Structure

```
selenium-demo
├── pom.xml
└── src
    └── test
        └── java
            ├── LoginTest.java      # login test cases
            ├── WaitTest.java       # explicit wait demonstration
            └── pages
                └── LoginPage.java  # Page Object for the login page
```

## What's Covered

- Locators (id, CSS selector)
- Page Object Model (`LoginPage` holds locators and actions, tests hold assertions)
- Explicit waits with `WebDriverWait` and `ExpectedConditions`
- TestNG annotations (`@BeforeMethod`, `@Test`, `@AfterMethod`) and assertions

## Test Cases

| Test | Description |
|------|-------------|
| `validLogin` | Logs in with a valid user and checks the inventory page URL |
| `wrongPassword` | Checks the error message for an incorrect password |
| `lockedOutUser` | Checks the error message for a locked-out user |
| `emptyUsername` | Checks the "Username is required" error |
| `WaitTest` | Shows a failure without a wait and a pass with an explicit wait |

Note: `WaitTest.withoutWait` is meant to fail. It demonstrates why waits are needed.

## Prerequisites

- JDK 17 or newer
- Maven (or the one bundled with IntelliJ)
- Google Chrome (Selenium Manager downloads the matching driver automatically)

## How to Run

Clone the repository:

```
git clone https://github.com/kaveeshaah/selenium-demo.git
cd selenium-demo
```

Run all tests from the command line:

```
mvn test
```

Or run from IntelliJ: right-click `LoginTest` and choose **Run 'LoginTest'**.

## Roadmap

- [ ] Dropdowns, alerts, frames, and windows
- [ ] Full flow: login, add to cart, checkout
- [ ] `BaseTest` class for shared setup
- [ ] Reports (Allure or Extent)
- [ ] CI with GitHub Actions
