# Selenium End-to-End Testing with Kotlin: 7-Day Intensive Learning Guide

> Goal: Become capable of designing, implementing, and maintaining real-world Selenium end-to-end test suites in Kotlin within one week.

**Prerequisites**

- Basic Kotlin knowledge
- Basic Git usage
- IntelliJ IDEA Community or Ultimate
- Java 17+
- Gradle

---

# Why Learn Selenium?

Selenium remains one of the most widely used browser automation frameworks in enterprise environments.

Learning Selenium teaches you:

- UI automation
- Browser behavior
- Test architecture
- Page Object Model (POM)
- Automated regression testing
- CI/CD integration
- Quality assurance practices

Many companies still use Selenium alongside Playwright and Cypress, making it valuable to understand.

---

# Tech Stack

Throughout the week use:

- Kotlin
- Selenium 4
- JUnit 5
- Gradle
- WebDriverManager
- ChromeDriver
- GitHub

Project structure:

```text
src
├── test
│   ├── pages
│   ├── tests
│   └── utils
```

Dependency example:

```kotlin
dependencies {
    testImplementation("org.seleniumhq.selenium:selenium-java:4.24.0")
    testImplementation("io.github.bonigarcia:webdrivermanager:5.9.2")
    testImplementation("org.junit.jupiter:junit-jupiter:5.11.0")
}
```

---

# Day 1: Selenium Fundamentals

## Learn

Understand:

- WebDriver
- Locators
- Browser automation lifecycle
- Finding elements
- Waiting strategies

Study:

- ID
- Name
- CSS Selector
- XPath

Example:

```kotlin
val driver = ChromeDriver()

driver.get("https://the-internet.herokuapp.com/login")

driver.findElement(By.id("username"))
    .sendKeys("tomsmith")

driver.findElement(By.id("password"))
    .sendKeys("SuperSecretPassword!")

driver.findElement(By.cssSelector("button"))
    .click()
```

---

## Project 1: Herokuapp Login Automation

Application:

https://the-internet.herokuapp.com

Tasks:

- Login successfully
- Verify success message
- Verify logout
- Verify invalid login errors

Skills learned:

- Navigation
- Assertions
- Element location

---

# Day 2: Waiting and Synchronization

## Learn

Most Selenium failures happen because elements load slowly.

Study:

```kotlin
WebDriverWait
```

Example:

```kotlin
val wait = WebDriverWait(driver, Duration.ofSeconds(10))

val button = wait.until(
    ExpectedConditions.elementToBeClickable(
        By.id("submit")
    )
)
```

Understand:

- Explicit waits
- Implicit waits
- Fluent waits

Avoid:

```kotlin
Thread.sleep()
```

---

## Project 2: Dynamic Loading

Application:

https://the-internet.herokuapp.com/dynamic_loading

Tasks:

- Click Start
- Wait for content
- Validate text appears

Skills:

- Synchronization
- Dynamic element handling

---

# Day 3: Forms and User Workflows

## Learn

Practice:

- Inputs
- Checkboxes
- Radio buttons
- Dropdowns

Example:

```kotlin
val dropdown = Select(
    driver.findElement(By.id("dropdown"))
)

dropdown.selectByVisibleText("Option 1")
```

---

## Project 3: SauceDemo E-Commerce Flow

Application:

https://www.saucedemo.com

Credentials:

```text
standard_user
secret_sauce
```

Automate:

1. Login
2. Add products
3. Open cart
4. Checkout
5. Verify order confirmation

Skills:

- Real user journeys
- Assertions
- Test organization

---

# Day 4: Page Object Model (POM)

## Learn

Never place Selenium code directly in tests.

Bad:

```kotlin
driver.findElement(...)
driver.findElement(...)
driver.findElement(...)
```

Good:

```kotlin
class LoginPage(
    private val driver: WebDriver
) {

    fun login(
        username: String,
        password: String
    ) {
        driver.findElement(By.id("user-name"))
            .sendKeys(username)

        driver.findElement(By.id("password"))
            .sendKeys(password)

        driver.findElement(By.id("login-button"))
            .click()
    }
}
```

---

## Project 4: Refactor SauceDemo

Create:

```text
pages/
├── LoginPage.kt
├── InventoryPage.kt
├── CartPage.kt
└── CheckoutPage.kt
```

Goal:

Complete entire checkout with zero Selenium code inside test files.

Skills:

- Clean architecture
- Maintainability

---

# Day 5: Complex UI Automation

## Learn

Handle:

- New tabs
- Alerts
- Frames
- Uploads
- Downloads

Example:

```kotlin
driver.switchTo().frame("frame-top")
```

Example:

```kotlin
driver.switchTo().alert().accept()
```

---

## Project 5: Test Automation Playground

Application:

https://www.uitestingplayground.com

Automate:

### Dynamic ID

```text
Dynamic ID
```

### Hidden Layers

```text
Hidden Layers
```

### AJAX Data

```text
AJAX Data
```

### Visibility

```text
Visibility
```

Skills:

- Real-world flaky UI scenarios
- Robust locators

---

# Day 6: Test Framework Architecture

## Learn

Create a scalable framework.

Structure:

```text
tests/
pages/
utils/
drivers/
base/
```

Base class:

```kotlin
open class BaseTest {

    lateinit var driver: WebDriver

    @BeforeEach
    fun setup() {
        WebDriverManager.chromedriver().setup()
        driver = ChromeDriver()
    }

    @AfterEach
    fun teardown() {
        driver.quit()
    }
}
```

---

## Project 6: Build a Mini Framework

Features:

- BaseTest
- Config file
- Page Objects
- Reusable waits
- Screenshot utility

Screenshot helper:

```kotlin
fun takeScreenshot(
    driver: WebDriver
) {
    val src = (
        driver as TakesScreenshot
    ).getScreenshotAs(OutputType.FILE)
}
```

Skills:

- Enterprise patterns
- Framework design

---

# Day 7: Full End-to-End Project

Build a portfolio-ready automation suite.

---

## Project 7A: OrangeHRM

Application:

https://opensource-demo.orangehrmlive.com

Credentials:

```text
Admin
admin123
```

Automate:

- Login
- Search employee
- Add employee
- Logout

Skills:

- HR application testing
- CRUD workflows

---

## Project 7B: Automation Exercise

Application:

https://automationexercise.com

Automate:

- Registration
- Login
- Product browsing
- Cart
- Checkout flow

Skills:

- E-commerce testing
- Complex workflows

---

# Advanced Topics After Week 1

Once comfortable, learn:

## Selenium Grid

Run tests in parallel.

Study:

```text
Docker Selenium Grid
Selenoid
BrowserStack
LambdaTest
```

---

## Reporting

Learn:

- Allure
- Extent Reports

Most requested in enterprise environments:

```text
JUnit5 + Selenium + Allure
```

---

## CI/CD

Add automated test execution.

Learn:

- GitHub Actions
- Jenkins
- Azure DevOps

Example flow:

```text
Pull Request
    ->
Run Selenium Suite
    ->
Generate Report
    ->
Pass / Fail
```

---

# Portfolio Projects

If your goal is employment, complete these three projects.

## 1. SauceDemo Automation Framework

Features:

- POM
- Screenshots
- Retry logic
- Reports
- GitHub Actions

---

## 2. OrangeHRM Automation Framework

Features:

- Employee management tests
- Data-driven tests
- CSV test data
- Tag-based execution

---

## 3. RouteForge Testing Project

Since you're interested in RouteForge, create a Selenium suite that tests:

### Dashboard

- Login
- Logout
- Session timeout

### Vehicles

- Add vehicle
- Edit vehicle
- Delete vehicle

### Routes

- Create route
- Save route
- Filter routes

### Maps

- Verify map rendering
- Verify pins
- Verify route calculations

### Reports

- Export CSV
- Download PDF
- Validate results

This gives you experience testing the exact kind of application you're interested in building.

---

# Recommended Learning Resources

## Selenium Official Documentation

https://www.selenium.dev/documentation/

---

## Baeldung

Excellent Selenium and Kotlin articles.

https://www.baeldung.com

---

## Test Automation University

Free full courses.

https://testautomationu.applitools.com

---

## YouTube

Search:

- Selenium Kotlin Tutorial
- Selenium Page Object Model
- Selenium Grid
- Selenium Framework from Scratch

---

# Expected Outcome

By the end of this week you should be able to:

✅ Write Selenium tests in Kotlin

✅ Locate elements reliably

✅ Use explicit waits correctly

✅ Build Page Object Models

✅ Create reusable test frameworks

✅ Automate full business workflows

✅ Run tests in CI/CD

✅ Have 3 portfolio projects suitable for GitHub

At that point you'll be operating at roughly a junior test automation engineer level and will have enough foundation to start learning more advanced tooling like Playwright while continuing to deepen your Selenium expertise.
