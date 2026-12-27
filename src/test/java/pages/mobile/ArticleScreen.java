package pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import java.util.Map;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import utils.Config;

public class ArticleScreen extends BaseScreen {
    private static final int MAX_SWIPES = 15;
    private final By webView = id("page_web_view");

    public ArticleScreen(AndroidDriver driver) {
        super(driver);
    }

    private By inArticle(String value) {
        return AppiumBy.xpath("//*[@text=\"" + value + "\" or @content-desc=\"" + value + "\"]");
    }

    public boolean hasTitle(String title) {
        visible(webView);
        return visible(inArticle(title)).isDisplayed();
    }

    /** Листает статью вниз, пока не появится элемент с заданным текстом. */
    public boolean scrollTo(String value) {
        visible(webView);
        Dimension size = driver.manage().window().getSize();
        for (int i = 0; i < MAX_SWIPES; i++) {
            if (isPresent(inArticle(value))) {
                return true;
            }
            driver.executeScript("mobile: scrollGesture", Map.of(
                    "left", size.width / 4, "top", size.height / 4,
                    "width", size.width / 2, "height", size.height / 2,
                    "direction", "down", "percent", 0.8));
        }
        return isPresent(inArticle(value));
    }
}
