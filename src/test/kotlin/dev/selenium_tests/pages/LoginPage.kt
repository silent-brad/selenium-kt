package dev.selenium_tests.pages

import org.openqa.selenium.By
import org.openqa.selenium.WebDriver

class LoginPage(
    private val driver: WebDriver
) {
    fun open() { driver.get("https://www.saucedemo.com/") }

    fun login(
        username: String,
        password: String,
    ) {
        driver.findElement(By.id("user-name"))
            .sendKeys(username)
        driver.findElement(By.id("password"))
            .sendKeys(password)
        driver.findElement(By.id("login-button"))
            .click()
    }
}