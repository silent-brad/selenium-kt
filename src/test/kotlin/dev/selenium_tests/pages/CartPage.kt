package dev.selenium_tests.pages

import org.openqa.selenium.By
import org.openqa.selenium.WebDriver
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait
import java.time.Duration

class CartPage(
    private val driver: WebDriver
) {
    fun openCart(): Int {
        driver.findElement(By.className("shopping_cart_link"))
            .click()
        val wait = WebDriverWait(driver, Duration.ofSeconds(10))
        wait.until(ExpectedConditions.urlContains("cart.html"))
        wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.id("checkout")))
        val inventoryItems = wait.until(
            ExpectedConditions.presenceOfAllElementsLocatedBy(
                By.cssSelector("[data-test='inventory-item']")))
        return inventoryItems.size
    }
}