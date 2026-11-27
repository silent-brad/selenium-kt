package dev.selenium_tests

import dev.selenium_tests.pages.CartPage
import dev.selenium_tests.pages.CheckoutPage
import dev.selenium_tests.pages.InventoryPage
import dev.selenium_tests.pages.LoginPage
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.openqa.selenium.WebDriver
import org.openqa.selenium.chrome.ChromeDriver
import org.openqa.selenium.chrome.ChromeOptions

class WorkflowTest {
    private companion object {
        const val VALID_USERNAME = "standard_user"
        const val VALID_PASSWORD = "secret_sauce"
        const val ORDER_CONFIRMATION =
            "Your order has been dispatched, and will arrive just as fast as the pony can get there!"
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
        val numberOfProducts = 3
        val loginPage = LoginPage(driver)
        loginPage.open()
        loginPage.login(VALID_USERNAME, VALID_PASSWORD)
        InventoryPage(driver).addProducts(numberOfProducts)
        assertEquals(numberOfProducts,
            CartPage(driver).openCart())
        assertEquals(ORDER_CONFIRMATION,
            CheckoutPage(driver).checkout())
    }
}

