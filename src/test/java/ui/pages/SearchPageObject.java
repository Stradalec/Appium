package ui.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class SearchPageObject extends MainPageObject {

    private static final By SEARCH_INIT_ELEMENT =
            By.id("org.wikipedia:id/search_container");

    private static final By SEARCH_INPUT =
            By.id("org.wikipedia:id/search_src_text");

    private static final String SEARCH_RESULT_BY_TITLE =
            "//*[@resource-id='org.wikipedia:id/page_list_item_title' and @text='%s']";

    public SearchPageObject(AndroidDriver driver) {
        super(driver);
    }

    public void initSearchInput() {
        waitForElementAndClick(SEARCH_INIT_ELEMENT);
        waitForElementPresent(SEARCH_INPUT);
    }

    public void typeSearchLine(String searchLine) {
        waitForElementAndClear(SEARCH_INPUT);
        waitForElementAndSendKeys(SEARCH_INPUT, searchLine);
    }

    public void clickByArticleWithTitle(String title) {
        By locator = By.xpath(
                String.format(SEARCH_RESULT_BY_TITLE, title)
        );

        waitForElementAndClick(locator);
    }
}