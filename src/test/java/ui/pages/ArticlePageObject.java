package ui.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class ArticlePageObject extends MainPageObject {

    private static final By MORE_OPTIONS =
            By.id("org.wikipedia:id/page_toolbar_button_show_overflow_menu");

    private static final By SAVE_ARTICLE =
            By.id("org.wikipedia:id/page_save");

    private static final By ADD_TO_LIST =
            By.xpath("//*[@text='Add to list']");

    private static final By CREATE_NEW_LIST =
            By.xpath("//*[@text='Create new']");

    private static final By LIST_NAME_INPUT =
            By.id("org.wikipedia:id/text_input");

    private static final By OK_BUTTON =
            By.id("android:id/button1");

    public ArticlePageObject(AndroidDriver driver) {
        super(driver);
    }

    public void openMoreOptions() {
        waitForElementAndClick(MORE_OPTIONS);
    }

    public void saveArticle() {
        waitForElementAndClick(SAVE_ARTICLE);
    }

    public void addArticleToNewList(String listName) {

        waitForElementAndClick(ADD_TO_LIST);

        new org.openqa.selenium.support.ui.WebDriverWait(
                driver, java.time.Duration.ofSeconds(15))
                .until(d ->
                        !d.findElements(LIST_NAME_INPUT).isEmpty()
                                || !d.findElements(CREATE_NEW_LIST).isEmpty()
                );

        if (driver.findElements(LIST_NAME_INPUT).isEmpty()) {
            waitForElementAndClick(CREATE_NEW_LIST);
        }

        waitForElementAndClear(LIST_NAME_INPUT);
        waitForElementAndSendKeys(LIST_NAME_INPUT, listName);
        waitForElementAndClick(OK_BUTTON);
    }
}