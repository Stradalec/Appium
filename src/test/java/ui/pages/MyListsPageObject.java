package ui.pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class MyListsPageObject {
    private final AndroidDriver driver;
    private final WebDriverWait wait;

    private final By savedTab =
            AppiumBy.accessibilityId("Saved");

    private final By listMenu =
            By.id("org.wikipedia:id/item_overflow_menu");

    private final By deleteList =
            By.xpath("//*[@resource-id='org.wikipedia:id/title' and @text='Delete list']");

    private final By confirmDelete =
            By.id("android:id/button1");

    public MyListsPageObject(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(15));
    }

    private By listByName(String name) {
        return By.xpath(
                "//*[@resource-id='org.wikipedia:id/item_title' and @text='"
                        + name + "']");
    }

    public void openSaved() {
        wait.until(ExpectedConditions
                .elementToBeClickable(savedTab)).click();
    }

    public void openList(String name) {
        wait.until(ExpectedConditions
                .elementToBeClickable(listByName(name))).click();
    }

    public void deleteCurrentList() {
        wait.until(ExpectedConditions
                .elementToBeClickable(listMenu)).click();

        wait.until(ExpectedConditions
                .elementToBeClickable(deleteList)).click();

        wait.until(ExpectedConditions
                .elementToBeClickable(confirmDelete)).click();
    }

    public void waitForListDeleted(String name) {
        wait.until(ExpectedConditions
                .visibilityOfElementLocated(savedTab));

        wait.until(ExpectedConditions
                .invisibilityOfElementLocated(listByName(name)));
    }
    public void waitForArticlePresent(String title) {
        By article = By.xpath(
                "//*[@text='" + title + "']");

        wait.until(ExpectedConditions
                .visibilityOfElementLocated(article));
    }
    public void returnToMainScreen() {

        for (int i = 0; i <= 5; i++) {

            try {
                new WebDriverWait(driver, Duration.ofSeconds(2))
                        .until(ExpectedConditions
                                .visibilityOfElementLocated(savedTab));

                return;

            } catch (org.openqa.selenium.TimeoutException e) {

                if (i == 5) {
                    throw new AssertionError(
                            "Не удалось вернуться на главный экран", e);
                }

                driver.navigate().back();
            }
        }
    }
}