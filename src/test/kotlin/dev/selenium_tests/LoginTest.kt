package dev.selenium_tests

import java.time.Duration
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.openqa.selenium.By
import org.openqa.selenium.WebDriver
import org.openqa.selenium.chrome.ChromeDriver
import org.openqa.selenium.chrome.ChromeOptions
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait

class LoginTest {
    private companion object {
        const val VALID_USERNAME = "tomsmith"
        const val VALID_PASSWORD = "SuperSecretPassword!"
    }

    private val options = ChromeOptions().apply {
        System.getenv("WEBDRIVER_BROWSER_BINARY")
            ?.takeIf { it.isNotBlank() }
            ?.let { setBinary(it) }
    }
    private lateinit var driver: WebDriver

    @BeforeEach
    fun setUp() { driver = ChromeDriver(options) }

    @AfterEach
    fun tearDown() { if (::driver.isInitialized) driver.quit() }

    @Test
    fun logsInSuccessfully() {
        logIn()
        assertFlashMessage("You logged into a secure area!")
    }

    @Test
    fun logsOutSuccessfully() {
        logIn()
        assertFlashMessage("You logged into a secure area!")

        driver.findElement(By.cssSelector(".button > .icon-signout"))
            .click()

        assertFlashMessage("You logged out of the secure area!")
    }

    @Test
    fun logsInUnsuccessfully() {
        logIn("invalid", "invalid")
        assertFlashMessage("Your username is invalid!", expectedClass = "error")
    }

    private fun logIn(
        username: String = VALID_USERNAME,
        password: String = VALID_PASSWORD
    ) {
        driver.get("https://the-internet.herokuapp.com/login")
        driver.findElement(By.id("username"))
            .sendKeys(username)
        driver.findElement(By.id("password"))
            .sendKeys(password)
        driver.findElement(By.cssSelector("button[type='submit']"))
            .click()
    }

    private fun assertFlashMessage(
        expectedText: String,
        expectedClass: String = "success"
    ) {
        val message = WebDriverWait(driver, Duration.ofSeconds(5))
            .until(ExpectedConditions.visibilityOfElementLocated(By.id("flash")))
        val classes = message.getAttribute("class")?.split(Regex("\\s+")).orEmpty()
        assertTrue(
            expectedClass in classes,
            "Expected flash message to have class '$expectedClass', actual classes: $classes"
        )
        assertTrue(
            message.text.contains(expectedText),
            "Expected flash message to contain: $expectedText"
        )
    }
}
