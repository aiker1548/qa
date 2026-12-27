package tests.mobile;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import java.net.MalformedURLException;
import java.net.URL;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.mobile.ArticleScreen;
import pages.mobile.MainScreen;
import pages.mobile.SearchScreen;
import utils.Config;

import static org.testng.Assert.assertTrue;

public class WikipediaTest {
    private AndroidDriver driver;
    private MainScreen main;

    @BeforeMethod
    public void launchApp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName(Config.get("device.name"))
                .setAppPackage(Config.get("app.package"))
                .setAppActivity(Config.get("app.activity"))
                .setAppWaitActivity("*")
                .setNoReset(false); // каждый тест начинает с чистого состояния
        driver = new AndroidDriver(new URL(Config.get("appium.url")), options);
        main = new MainScreen(driver).skipOnboarding();
    }

    @AfterMethod(alwaysRun = true)
    public void quit() {
        if (driver != null) {
            driver.quit();
        }
    }

    @DataProvider
    public Object[][] queries() {
        return new Object[][]{{"Albert Einstein"}, {"Isaac Newton"}};
    }

    @Test(dataProvider = "queries", description = "Поиск возвращает нужную статью")
    public void searchShowsArticle(String title) {
        SearchScreen search = main.openSearch().search(title);
        assertTrue(search.hasResult(title), "Нет результата: " + title);
    }

    @Test(description = "Открытая статья имеет ожидаемый заголовок")
    public void openedArticleHasTitle() {
        ArticleScreen article = main.openSearch().search("Albert Einstein").openResult("Albert Einstein");
        assertTrue(article.hasTitle("Albert Einstein"));
    }

    @Test(description = "Статью можно прокрутить до раздела")
    public void articleScrollsToSection() {
        ArticleScreen article = main.openSearch().search("Albert Einstein").openResult("Albert Einstein");
        assertTrue(article.scrollTo("Life and career"), "Раздел не найден");
    }
}
