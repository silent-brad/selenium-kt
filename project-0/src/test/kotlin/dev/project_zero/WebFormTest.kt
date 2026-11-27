package dev.project_zero

import java.time.Duration
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.TestInstance
import org.openqa.selenium.WebDriver
import org.openqa.selenium.By
import org.openqa.selenium.chrome.ChromeDriver
import org.openqa.selenium.chrome.ChromeOptions
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class WebFormTest {
    private val BravePath = "/Applications/Brave Browser.app/Contents/MacOS/Brave Browser"
    private val options = ChromeOptions().setBinary(BravePath)
    private lateinit var driver: WebDriver

    @Test
    fun submitsTextAndDisplaysConfirmation() {
        driver = ChromeDriver(options)
        driver.get("https://www.selenium.dev/selenium/web/web-form.html")

        assertEquals("Web form", driver.title)

        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(500))

        val textInput = driver.findElement(By.id("my-text-id"))
        val submitButton = driver.findElement(By.cssSelector("button[type='submit']"))
        textInput.sendKeys("Hello")
        submitButton.click()

        val confirmation = driver.findElement(By.id("message"))
        assertEquals("Received!", confirmation.text)

        driver.quit()
    }
}