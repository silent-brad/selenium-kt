package dev.selenium_tests.pages

import org.openqa.selenium.By
import org.openqa.selenium.WebDriver
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait
import java.time.Duration

class InventoryPage(
    private val driver: WebDriver
) {
    fun addProducts(numberOfProducts: Int) {
        val inventoryItems = WebDriverWait(driver, Duration.ofSeconds(10))
            .until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                By.cssSelector("[data-test='inventory-item']")))

        require(numberOfProducts in 0..inventoryItems.size) {
            "Requested $numberOfProducts products, but only ${inventoryItems.size} are available"
        }
        inventoryItems.take(numberOfProducts).forEach { inventoryItem ->
            inventoryItem.findElement(
                By.cssSelector("[id^='add-to-cart-']"))
                .click()
        }
    }
}