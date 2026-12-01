package dev.selenium_tests.pages

import org.openqa.selenium.By
import org.openqa.selenium.WebDriver
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait
import java.time.Duration

class AjaxPage(
    private val driver: WebDriver,
) {
    fun open() {
        driver.get("https://www.uitestingplayground.com/ajax")
    }

    fun loadData(): String {
        WebDriverWait(driver, Duration.ofSeconds(10))
            .until(ExpectedConditions.elementToBeClickable(
                By.id("ajaxButton")))
            .click()

        val wait = WebDriverWait(driver, Duration.ofSeconds(30))
        val contentElement = By.xpath("//*[@id='content']/p")
        wait.until(
            ExpectedConditions.textToBePresentInElementLocated(
                contentElement,
                "Data loaded with AJAX get request."))
        return driver.findElement(contentElement).text
    }
}