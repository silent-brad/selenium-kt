package dev.selenium_tests

import java.time.Duration
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.openqa.selenium.By
import org.openqa.selenium.WebDriver
import org.openqa.selenium.chrome.ChromeDriver
import org.openqa.selenium.chrome.ChromeOptions
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait

class WorkflowTest {
    private companion object {
        const val VALID_USERNAME = "standard_user"
        const val VALID_PASSWORD = "secret_sauce"

        const val BASE_URL = "https://www.saucedemo.com/"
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
    fun shop() {
        logIn()
        addProducts()
        openCart()
        checkout()
    }

    private fun logIn(
        username: String = VALID_USERNAME,
        password: String = VALID_PASSWORD
    ) {
        driver.get(BASE_URL)
        driver.findElement(By.id("user-name"))
            .sendKeys(username)
        driver.findElement(By.id("password"))
            .sendKeys(password)
        driver.findElement(By.id("login-button"))
            .click()
    }

    private fun addProducts() {
        val inventoryItems = WebDriverWait(driver, Duration.ofSeconds(10)).until(
            ExpectedConditions.presenceOfAllElementsLocatedBy(
                By.cssSelector("[data-test='inventory-item']")))

        for (i in 0..2) {
            val inventoryItem = inventoryItems[i]
            inventoryItem.findElement(
                By.cssSelector("[id^='add-to-cart-']"))
                .click()
        }
    }

    private fun openCart() {
        driver.findElement(By.className("shopping_cart_link"))
            .click()
        val wait = WebDriverWait(driver, Duration.ofSeconds(10))
        wait.until(ExpectedConditions.urlContains("cart.html"))
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("checkout")))
        val inventoryItems = wait.until(
            ExpectedConditions.presenceOfAllElementsLocatedBy(
                By.cssSelector("[data-test='inventory-item']")))
        assertTrue(inventoryItems.isNotEmpty())
        assertEquals(3, inventoryItems.size)
    }

    private fun checkout() {
        val wait = WebDriverWait(driver, Duration.ofSeconds(10))
        driver.findElement(By.id("checkout"))
            .click()

        // First page

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("first-name")))
        driver.findElement(By.id("first-name"))
            .sendKeys("John")
        driver.findElement(By.id("last-name"))
            .sendKeys("Smith")
        driver.findElement(By.id("postal-code"))
            .sendKeys("33311")
        driver.findElement(By.id("continue"))
            .click()

        // Second page

        wait.until(ExpectedConditions.urlContains("checkout-step-two.html"))
        val cartItems = wait.until(
            ExpectedConditions.presenceOfAllElementsLocatedBy(
                By.cssSelector("[data-test='inventory-item']")))
        assertTrue(cartItems.isNotEmpty())
        assertEquals(3, cartItems.size)

        driver.findElement(By.id("finish"))
            .click()

        // Confirmation page
        val completeText = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("[data-test='complete-text']")))
        assertEquals(
            "Your order has been dispatched, and will arrive just as fast as the pony can get there!",
            completeText.text
        )
    }
}

