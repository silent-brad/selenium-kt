package dev.selenium_tests

import java.time.Duration
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNotEquals
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.openqa.selenium.By
import org.openqa.selenium.WebDriver
import org.openqa.selenium.chrome.ChromeDriver
import org.openqa.selenium.chrome.ChromeOptions
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait

class DynamicLoadingTest {
    val url = "https://the-internet.herokuapp.com/dynamic_loading"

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
    fun visibilityOfElementLocatedOne() {
        driver.get(url + "/1")
        driver.findElement(By.cssSelector("#start button"))
            .click()

        val message = WebDriverWait(driver, Duration.ofSeconds(10))
            .until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("#finish h4")
            ))

        val loader = driver.findElement(By.id("loading"))
        assertEquals("none", loader.getCssValue("display"))

        assertNotEquals("none", message.getCssValue("display"))
        assertEquals("Hello World!", message.text)
    }

    @Test
    fun visibilityOfElementLocatedTwo() {
        driver.get(url + "/2")
        driver.findElement(By.cssSelector("#start button"))
            .click()

        val message = WebDriverWait(driver, Duration.ofSeconds(10))
            .until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("#finish h4")
            ))
        assertEquals("Hello World!", message.text)
    }
}
