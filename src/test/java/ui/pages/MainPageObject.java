package ui.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPageObject {

    protected AndroidDriver driver;

    public MainPageObject(AndroidDriver driver) {
        this.driver = driver;
    }

    public WebElement waitForElementPresent(By locator) {
        return new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    public void waitForElementAndClick(By locator) {
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.elementToBeClickable(locator))
                .click();
    }

    public void waitForElementAndSendKeys(By locator, String text) {
        waitForElementPresent(locator).sendKeys(text);
    }

    public void waitForElementAndClear(By locator) {
        waitForElementPresent(locator).clear();
    }

    public boolean waitForElementNotPresent(By locator) {
        return new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }
}