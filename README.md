# scanO QA Assignment - SauceDemo Automation Framework

This is a fresher-friendly Selenium automation framework for [SauceDemo](https://www.saucedemo.com/). It uses Java, Selenium WebDriver, TestNG, Maven, WebDriverManager, ChromeDriver, and a simple Page Object Model.

## Tech Stack

| Tool | Purpose |
| --- | --- |
| Java | Programming language |
| Selenium WebDriver | Browser automation |
| TestNG | Test execution and assertions |
| Maven | Dependency management and test execution |
| WebDriverManager | Automatically manages ChromeDriver |
| ChromeDriver | Runs tests on Google Chrome |

## Project Structure

```text
scanO-QA-Assignment/
|
├── src/test/java
│   ├── base
│   │   └── BaseTest.java
│   ├── pages
│   │   ├── LoginPage.java
│   │   ├── ProductsPage.java
│   │   ├── CartPage.java
│   │   └── CheckoutPage.java
│   ├── tests
│   │   ├── LoginTest.java
│   │   ├── CartTest.java
│   │   └── CheckoutTest.java
│   └── utils
│       └── ScreenshotUtils.java
├── screenshots/
├── test-output/
├── pom.xml
├── testng.xml
└── README.md
```

## Automated Scenarios

1. Successful Login
2. Add Product To Cart
3. Successful Checkout

## File Explanations and Interview Points

### pom.xml

**Why this file exists:**  
`pom.xml` is the Maven configuration file. It stores project information, dependencies, Java version, and the Surefire plugin configuration for running TestNG tests.

**Important points to explain:**

- Selenium dependency is used for browser automation.
- TestNG dependency is used for annotations and assertions.
- WebDriverManager avoids manually downloading ChromeDriver.
- Maven Surefire plugin runs tests from `testng.xml`.

### testng.xml

**Why this file exists:**  
`testng.xml` controls which test classes should run as part of the suite.

**Important points to explain:**

- It groups all automation tests in one regression suite.
- It helps run tests from Eclipse or Maven.
- More classes can be added easily in future.

### BaseTest.java

**Why this file exists:**  
`BaseTest` contains common setup and teardown code used by all test classes.

**Important methods:**

- `setUp()` launches Chrome, creates the explicit wait, and opens SauceDemo.
- `tearDown()` captures a screenshot if the test fails and then closes the browser.

**Interview explanation:**  
Common browser code is kept in `BaseTest` so every test does not repeat WebDriver setup and cleanup.

### LoginPage.java

**Why this file exists:**  
This page class stores login page locators and actions.

**Important methods:**

- `enterUsername()` enters the username.
- `enterPassword()` enters the password.
- `clickLoginButton()` clicks login and returns `ProductsPage`.
- `login()` combines the login steps into one reusable method.

**Interview explanation:**  
The Page Object Model keeps page actions separate from test logic, making tests cleaner and easier to maintain.

### ProductsPage.java

**Why this file exists:**  
This page class handles the products page after successful login.

**Important methods:**

- `isProductsPageDisplayed()` verifies that the Products page is visible.
- `addBackpackToCart()` adds Sauce Labs Backpack to the cart.
- `getCartBadgeText()` reads the cart count.
- `openCart()` navigates to the cart page.

**Interview explanation:**  
If a locator changes on the products page, we update only this page class instead of changing multiple tests.

### CartPage.java

**Why this file exists:**  
This page class handles cart page verification and checkout navigation.

**Important methods:**

- `isCartPageDisplayed()` confirms the cart page opened.
- `isProductInCart()` checks that the expected product is present.
- `clickCheckout()` opens the checkout page.

**Interview explanation:**  
Cart-related actions are kept in `CartPage`, which improves readability and supports reuse.

### CheckoutPage.java

**Why this file exists:**  
This page class handles checkout form entry, checkout overview, and order completion.

**Important methods:**

- `enterCheckoutInformation()` fills first name, last name, and postal code.
- `clickContinue()` moves to checkout overview.
- `clickFinish()` places the order.
- `getConfirmationMessage()` verifies the final success message.

**Interview explanation:**  
The checkout flow is broken into small reusable actions instead of putting all Selenium code directly inside the test.

### ScreenshotUtils.java

**Why this file exists:**  
This utility captures screenshots when a test fails.

**Important method:**

- `captureScreenshot()` saves a screenshot inside the `screenshots` folder with the test name and timestamp.

**Interview explanation:**  
Failure screenshots help debug what happened at the time of failure.

### Test Classes

**LoginTest.java**

- Verifies login using valid credentials.
- Asserts that the Products page is displayed.

**CartTest.java**

- Logs in.
- Adds one product to the cart.
- Verifies cart count and product name.

**CheckoutTest.java**

- Logs in.
- Adds a product.
- Completes checkout.
- Verifies the success confirmation message.

## How To Run

### Prerequisites

- Java 11 or above
- Maven installed
- Google Chrome installed
- Eclipse IDE

### Run From Command Line

```bash
cd scanO-QA-Assignment
mvn clean test
```

### Run From Eclipse

1. Open Eclipse.
2. Import project as an existing Maven project.
3. Right-click `testng.xml`.
4. Select `Run As > TestNG Suite`.

## Expected Output

- Chrome browser opens.
- Tests run on SauceDemo.
- TestNG report is generated inside `test-output`.
- Screenshots are saved inside `screenshots` only when a test fails.

## Manual Test Cases

| TC ID | Test Scenario | Steps | Expected Result |
| --- | --- | --- | --- |
| TC_01 | Valid login | Enter valid username and password, click Login | User should land on Products page |
| TC_02 | Invalid username login | Enter invalid username and valid password, click Login | Error message should be displayed |
| TC_03 | Invalid password login | Enter valid username and invalid password, click Login | Error message should be displayed |
| TC_04 | Empty login fields | Click Login without entering credentials | Required error should be displayed |
| TC_05 | Locked user login | Login with `locked_out_user` | Locked out error should be displayed |
| TC_06 | Product list visibility | Login successfully | Product list should be visible |
| TC_07 | Add one product to cart | Click Add to cart for one item | Cart badge should show 1 |
| TC_08 | Remove product from products page | Add product, then click Remove | Cart badge should be removed |
| TC_09 | Open cart | Click cart icon | Cart page should open |
| TC_10 | Verify product in cart | Add Backpack and open cart | Backpack should be displayed in cart |
| TC_11 | Remove product from cart | Add product, open cart, click Remove | Product should be removed |
| TC_12 | Continue shopping | Open cart and click Continue Shopping | Products page should open |
| TC_13 | Checkout with valid data | Add product, open cart, enter valid checkout details | Checkout overview should open |
| TC_14 | Checkout with empty first name | Leave first name blank and continue | First name error should be displayed |
| TC_15 | Checkout with empty last name | Leave last name blank and continue | Last name error should be displayed |
| TC_16 | Checkout with empty postal code | Leave postal code blank and continue | Postal code error should be displayed |
| TC_17 | Finish checkout | Complete checkout and click Finish | Success message should be displayed |
| TC_18 | Logout | Open side menu and click Logout | Login page should be displayed |
| TC_19 | Sort products by price | Select price low to high | Products should be sorted correctly |
| TC_20 | Reset app state | Add product, reset app state from menu | Cart should become empty |

## Bug Reports / Improvement Suggestions

### 1. Postal code accepts alphabets and special characters

- **Module:** Checkout
- **Steps:** Add product, go to checkout, enter letters or symbols in postal code, continue.
- **Actual Result:** Application accepts non-numeric postal code.
- **Expected Result:** Postal code should validate allowed format.
- **Severity:** Low
- **Type:** Improvement

### 2. Checkout allows unrealistic names

- **Module:** Checkout
- **Steps:** Enter numbers or symbols in first name and last name fields.
- **Actual Result:** Form accepts invalid names.
- **Expected Result:** Name fields should validate proper input.
- **Severity:** Low
- **Type:** Improvement

### 3. No confirmation popup before placing order

- **Module:** Checkout Overview
- **Steps:** Click Finish on checkout overview page.
- **Actual Result:** Order completes immediately.
- **Expected Result:** Application may show a confirmation step before placing order.
- **Severity:** Low
- **Type:** UX Improvement

### 4. Error messages are generic for login failures

- **Module:** Login
- **Steps:** Try invalid username or invalid password.
- **Actual Result:** Same error style is shown for different login failures.
- **Expected Result:** Clearer error handling may improve user experience.
- **Severity:** Low
- **Type:** Improvement

### 5. Cart icon has limited accessibility information

- **Module:** Header / Cart
- **Steps:** Inspect cart icon accessibility label.
- **Actual Result:** Cart is mostly represented visually.
- **Expected Result:** Cart icon should have clear accessible text for screen readers.
- **Severity:** Medium
- **Type:** Accessibility Improvement

## Common Interview Questions

### 1. What is Page Object Model?

Page Object Model is a design pattern where each web page has a separate Java class. Locators and page actions are kept in page classes, while test classes contain only test steps and assertions.

### 2. Why did you use BaseTest?

`BaseTest` avoids repeated setup and teardown code. It starts the browser before each test and closes it after each test.

### 3. Why did you use explicit waits?

Explicit waits wait for a specific condition, such as an element becoming visible or clickable. They are more reliable than `Thread.sleep`.

### 4. Why did you use WebDriverManager?

WebDriverManager automatically manages browser driver binaries. This avoids manually downloading ChromeDriver.

### 5. Why are screenshots captured only on failure?

Failure screenshots help debugging while keeping the project folder clean for passed tests.

### 6. What assertions did you use?

I used TestNG assertions such as `Assert.assertTrue` and `Assert.assertEquals` to verify actual and expected results.

### 7. How can this framework be improved later?

It can be improved by adding config files, data-driven tests, listeners, reports, cross-browser execution, and CI/CD integration. For this assignment, I kept the design simple and fresher-friendly.

### 8. Why did you avoid Thread.sleep?

`Thread.sleep` waits for a fixed time even if the element is ready earlier. Explicit waits are better because they wait only until the required condition is met.

## GitHub Submission Guidance

1. Create a new GitHub repository named `scanO-QA-Assignment`.
2. Push the complete project folder.
3. Make sure these files are included:
   - `src/test/java`
   - `pom.xml`
   - `testng.xml`
   - `README.md`
4. Do not upload unnecessary local IDE files if not required.
5. Add screenshots only if you want to show failed-test evidence.
6. In the submission message, mention:
   - Project uses Java, Selenium, TestNG, Maven, and POM.
   - Tests can be run using `mvn clean test`.
   - Automated scenarios are login, add to cart, and checkout.

## Final Notes

This framework is intentionally simple. It follows good QA automation practices without using advanced enterprise-level design. The code is readable, reusable, and suitable for a fresher QA automation assignment.
