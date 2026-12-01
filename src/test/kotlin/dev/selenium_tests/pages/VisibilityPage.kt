package dev.selenium_tests.pages

import org.openqa.selenium.By
import org.openqa.selenium.WebDriver
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait
import java.time.Duration

data class VisibilityState(
    val removedButtonAbsent: Boolean,
    val zeroWidthButtonHasZeroWidth: Boolean,
    val overlappedButtonVisible: Boolean,
    val hidingLayerVisible: Boolean,
    val transparentButtonHasZeroOpacity: Boolean,
    val invisibleButtonIsHidden: Boolean,
    val displayNoneButtonIsHidden: Boolean,
    val offscreenButtonHasOffscreenClass: Boolean,
)

class VisibilityPage(
    private val driver: WebDriver,
) {

    private val hideButton = By.id("hideButton")
    private val removedButton = By.id("removedButton")
    private val zeroWidthButton = By.id("zeroWidthButton")
    private val overlappedButton = By.id("overlappedButton")
    private val hidingLayer = By.id("hidingLayer")
    private val transparentButton = By.id("transparentButton")
    private val invisibleButton = By.id("invisibleButton")
    private val displayNoneButton = By.id("notdisplayedButton")
    private val offscreenButton = By.id("offscreenButton")

    fun open() {
        driver.get("https://www.uitestingplayground.com/visibility")
        wait.until(ExpectedConditions
            .presenceOfElementLocated(hideButton))
    }

    fun hideButtons() {
        val removedButtonElement = wait.until(
            ExpectedConditions.presenceOfElementLocated(
                removedButton))
        driver.findElement(hideButton).click()
        wait.until(ExpectedConditions.stalenessOf(
            removedButtonElement))
        wait.until(ExpectedConditions
            .visibilityOfElementLocated(hidingLayer))
    }

    fun readButtonVisibility(): VisibilityState {
        val zeroWidthElement = driver.findElement(zeroWidthButton)
        val overlappedElement = driver.findElement(overlappedButton)
        val hidingLayerElement = driver.findElement(hidingLayer)
        val transparentElement = driver.findElement(transparentButton)
        val invisibleElement = driver.findElement(invisibleButton)
        val displayNoneElement = driver.findElement(displayNoneButton)
        val offscreenElement = driver.findElement(offscreenButton)

        return VisibilityState(
            removedButtonAbsent = driver.findElements(removedButton)
                .isEmpty(),
            zeroWidthButtonHasZeroWidth = zeroWidthElement.size.width == 0,
            overlappedButtonVisible = overlappedElement.isDisplayed,
            hidingLayerVisible = hidingLayerElement.isDisplayed,
            transparentButtonHasZeroOpacity =
                transparentElement.getCssValue("opacity") == "0",
            invisibleButtonIsHidden =
                invisibleElement.getCssValue("visibility") == "hidden",
            displayNoneButtonIsHidden =
                displayNoneElement.getCssValue("display") == "none",
            offscreenButtonHasOffscreenClass =
                offscreenElement.getAttribute("class")
                    .orEmpty()
                    .contains("offscreen"),
        )
    }

    fun clickOverlappedButton() { driver.findElement(overlappedButton).click() }

    private val wait by lazy { WebDriverWait(driver, Duration.ofSeconds(10)) }

}
