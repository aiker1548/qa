package pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;

public class MainScreen extends BaseScreen {
    private final By skipText = text("Skip");
    private final By skipButton = id("fragment_onboarding_skip_button");
    private final By forward = AppiumBy.accessibilityId("Forward");
    private final By searchTab = text("Search");
    private final By searchCard = id("search_card");
    private final By searchInput = id("search_src_text");
    private final By widgetPopup = text("A Faster way to Search");

    public MainScreen(AndroidDriver driver) {
        super(driver);
    }

    /** Проходит приветственные экраны и дожидается нижнего меню. */
    public MainScreen skipOnboarding() {
        wait.ignoring(StaleElementReferenceException.class).until(d -> {
            if (isPresent(searchTab)) {
                return true;
            }
            for (By button : new By[]{skipText, skipButton, forward}) {
                if (isPresent(button)) {
                    d.findElement(button).click();
                    break;
                }
            }
            return false;
        });
        return this;
    }

    /** Открывает поиск, по пути закрывая окно с предложением виджета. */
    public SearchScreen openSearch() {
        wait.ignoring(StaleElementReferenceException.class).until(d -> {
            if (isPresent(searchInput)) {
                return true;
            }
            if (isPresent(widgetPopup)) {
                driver.navigate().back();
            } else if (isPresent(searchCard)) {
                d.findElement(searchCard).click();
            } else if (isPresent(searchTab)) {
                d.findElement(searchTab).click();
            }
            return false;
        });
        return new SearchScreen(driver);
    }
}