package dev.selenium_tests.pages

import org.openqa.selenium.By
import org.openqa.selenium.WebDriver
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait
import java.time.Duration

class CheckoutPage(
    private val driver: WebDriver
) {
    fun checkout(): String {
        driver.findElement(By.id("checkout")).click()

        val wait = WebDriverWait(driver, Duration.ofSeconds(10))
        firstPage(wait)
        secondPage(wait)

        // Confirmation page
        val completeText = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("[data-test='complete-text']")))
        return completeText.text
    }

    private fun firstPage(wait: WebDriverWait) {
        wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.id("first-name")))
        driver.findElement(By.id("first-name"))
            .sendKeys("John")
        driver.findElement(By.id("last-name"))
            .sendKeys("Smith")
        driver.findElement(By.id("postal-code"))
            .sendKeys("33311")
        driver.findElement(By.id("continue"))
            .click()
    }

    private fun secondPage(wait: WebDriverWait) {
        wait.until(
            ExpectedConditions
                .urlContains("checkout-step-two.html"))
        wait.until(
            ExpectedConditions.presenceOfAllElementsLocatedBy(
                By.cssSelector("[data-test='inventory-item']")))
        wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("finish")))
        driver.findElement(By.id("finish"))
            .click()
    }
}