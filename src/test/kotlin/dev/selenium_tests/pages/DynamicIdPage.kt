package dev.selenium_tests.pages

import org.openqa.selenium.By
import org.openqa.selenium.WebDriver
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait
import java.time.Duration

class DynamicIdPage(
    private val driver: WebDriver,
) {
    fun open() { driver.get("https://www.uitestingplayground.com/dynamicid/") }

    fun clickButtonsWithDynamicId() {

        clickButtonWithDynamicId()
        driver.navigate().refresh()
        clickButtonWithDynamicId()
    }

    private fun clickButtonWithDynamicId() {
        WebDriverWait(driver, Duration.ofSeconds(10))
            .until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath(
                    "//button[normalize-space()='Button with Dynamic ID']")))
            .click()
    }
}