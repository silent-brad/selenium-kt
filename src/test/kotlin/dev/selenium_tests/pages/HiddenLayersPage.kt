package dev.selenium_tests.pages

import org.openqa.selenium.By
import org.openqa.selenium.WebDriver
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait
import java.time.Duration

class HiddenLayersPage(
    private val driver: WebDriver,
) {
    fun open() {
        driver.get("https://www.uitestingplayground.com/hiddenlayers")
    }

    fun clickGreenButton() {
        WebDriverWait(driver, Duration.ofSeconds(10))
            .until(ExpectedConditions.elementToBeClickable(
                By.id("greenButton")))
            .click()
    }

    fun waitForBlueButton() {
        WebDriverWait(driver, Duration.ofSeconds(10))
            .until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.id("blueButton")))
    }
}