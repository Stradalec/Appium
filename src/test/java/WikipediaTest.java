import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import ui.pages.SearchPageObject;
import ui.pages.ArticlePageObject;
import ui.pages.MyListsPageObject;

import java.net.URL;

public class WikipediaTest {

    private AndroidDriver driver;

    @Before
    public void setUp() throws Exception {

        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setDeviceName("Android Device")
                .setUdid("emulator-5554")
                .setAutomationName("UiAutomator2")
                .setAppPackage("org.wikipedia")
                .setAppActivity("org.wikipedia.main.MainActivity")
                .setNoReset(true);

        driver = new AndroidDriver(
                new URL("http://127.0.0.1:4723"),
                options
        );


        driver.terminateApp("org.wikipedia");
        driver.activateApp("org.wikipedia");

        System.out.println("Wikipedia restarted");
    }

    @Test
    public void testSaveAndDeleteArticle() {

        String articleTitle = "Хоббит, или Туда и обратно";
        String listName = "Хоббит";

        SearchPageObject searchPage =
                new SearchPageObject(driver);

        ArticlePageObject articlePage =
                new ArticlePageObject(driver);

        MyListsPageObject myListsPage =
                new MyListsPageObject(driver);


        searchPage.initSearchInput();
        searchPage.typeSearchLine(articleTitle);
        searchPage.clickByArticleWithTitle(articleTitle);

        System.out.println("Article opened: SUCCESS");


        articlePage.openMoreOptions();
        articlePage.saveArticle();


        articlePage.addArticleToNewList(listName);

        System.out.println("Reading list created: SUCCESS");


        myListsPage.returnToMainScreen();


        myListsPage.openSaved();
        myListsPage.openList(listName);


        myListsPage.waitForArticlePresent(articleTitle);

        System.out.println("Article found in list: SUCCESS");


        myListsPage.deleteCurrentList();

        myListsPage.waitForListDeleted(listName);

        System.out.println("Reading list deleted: SUCCESS");
        System.out.println("TEST COMPLETED SUCCESSFULLY");
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}