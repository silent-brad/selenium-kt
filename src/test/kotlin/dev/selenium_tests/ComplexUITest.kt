package dev.selenium_tests

import dev.selenium_tests.pages.AjaxPage
import dev.selenium_tests.pages.DynamicIdPage
import dev.selenium_tests.pages.HiddenLayersPage
import dev.selenium_tests.pages.VisibilityPage
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.Assertions.assertAll
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.openqa.selenium.ElementClickInterceptedException
import org.openqa.selenium.WebDriver
import org.openqa.selenium.chrome.ChromeDriver
import org.openqa.selenium.chrome.ChromeOptions

class ComplexUITest {
    private val options = ChromeOptions().apply {
        System.getenv("WEBDRIVER_BROWSER_BINARY")
            ?.takeIf { it.isNotBlank() }
            ?.let { setBinary(it) }
    }
    private lateinit var driver: WebDriver

    @BeforeEach
    fun setUp() { driver = ChromeDriver(options) }

    @AfterEach
    fun tearDown() { if (::driver.isInitialized) driver.quit() }

    @Test
    fun dynamicId() {
        val dynamicIdPage = DynamicIdPage(driver)
        dynamicIdPage.open()
        dynamicIdPage.clickButtonsWithDynamicId()
    }

    @Test
    fun hiddenLayers() {
        val hiddenLayersPage = HiddenLayersPage(driver)
        hiddenLayersPage.open()
        hiddenLayersPage.clickGreenButton()
        hiddenLayersPage.waitForBlueButton()
        assertThrows(ElementClickInterceptedException::class.java) {
            hiddenLayersPage.clickGreenButton()
        }
    }

    @Test
    fun ajaxData() {
        val ajaxPage = AjaxPage(driver)
        ajaxPage.open()
        assertEquals(
            "Data loaded with AJAX get request.",
            ajaxPage.loadData())
    }

    @Test
    fun visibility() {
        val visibilityPage = VisibilityPage(driver)
        visibilityPage.open()
        visibilityPage.hideButtons()
        val state = visibilityPage.readButtonVisibility()

        assertAll(
            { assertTrue(state.removedButtonAbsent,
                "Removed button should leave the DOM") },
            { assertTrue(state.zeroWidthButtonHasZeroWidth,
                "Zero-width button should have zero width") },
            { assertTrue(state.overlappedButtonVisible,
                "Overlapped button should remain displayed") },
            { assertTrue(state.hidingLayerVisible,
                "Hiding layer should cover the overlapped button") },
            { assertTrue(state.transparentButtonHasZeroOpacity,
                "Transparent button should have zero opacity") },
            { assertTrue(state.invisibleButtonIsHidden,
                "Invisible button should have hidden visibility") },
            { assertTrue(state.displayNoneButtonIsHidden,
                "Display-none button should not be displayed") },
            { assertTrue(state.offscreenButtonHasOffscreenClass,
                "Offscreen button should have the offscreen class") },
            {
                assertThrows(ElementClickInterceptedException::class.java) {
                    visibilityPage.clickOverlappedButton()
                }
            },
        )
    }
}