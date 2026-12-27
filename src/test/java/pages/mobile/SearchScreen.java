package pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class SearchScreen extends BaseScreen {
    private final By input = id("search_src_text");

    public SearchScreen(AndroidDriver driver) {
        super(driver);
    }

    public SearchScreen search(String query) {
        visible(input).sendKeys(query);
        return this;
    }

    /** Результат с точным названием; поле ввода (EditText) исключается. */
    private By result(String title) {
        return AppiumBy.xpath("//android.widget.TextView[@text=\"" + title + "\"]");
    }

    public boolean hasResult(String title) {
        return visible(result(title)).isDisplayed();
    }

    public ArticleScreen openResult(String title) {
        visible(result(title)).click();
        return new ArticleScreen(driver);
    }
}
