package dev.selenium_tests

import java.time.Duration
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.openqa.selenium.By
import org.openqa.selenium.chrome.ChromeDriver
import org.openqa.selenium.chrome.ChromeOptions
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait

class WebFormTest {
    private val bravePath = "/Applications/Brave Browser.app/Contents/MacOS/Brave Browser"

    @Test
    fun submitsTextAndDisplaysConfirmation() {
        val driver = ChromeDriver(ChromeOptions().setBinary(bravePath))

        try {
            driver.get("https://www.selenium.dev/selenium/web/web-form.html")

            assertEquals("Web form", driver.title)

            driver.findElement(By.id("my-text-id")).sendKeys("Hello")
            driver.findElement(By.cssSelector("button[type='submit']")).click()

            val confirmation = WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(By.id("message")))
            assertEquals("Received!", confirmation.text)
        } finally {
            driver.quit()
        }
    }
}
