package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Главная страница, страницы категорий и пагинации. */
public class CatalogPage extends BasePage {
    private final By heading = By.cssSelector(".page-header h1");
    private final By sidebar = By.cssSelector(".side_categories");
    private final By books = By.cssSelector("article.product_pod");
    private final By bookLinks = By.cssSelector("article.product_pod h3 a");
    private final By totalCount = By.cssSelector("form.form-horizontal strong");
    private final By nextButton = By.cssSelector("li.next a");
    private final By pageIndicator = By.cssSelector("li.current");

    public CatalogPage(WebDriver driver) {
        super(driver);
    }

    public CatalogPage open(String url) {
        driver.get(url);
        return this;
    }

    public CatalogPage selectCategory(String name) {
        click(By.xpath("//div[@class='side_categories']//a[normalize-space()='" + name + "']"));
        visible(By.xpath("//div[contains(@class,'page-header')]/h1[text()='" + name + "']"));
        return this;
    }

    public String heading() {
        return visible(heading).getText();
    }

    public boolean isSidebarDisplayed() {
        return visible(sidebar).isDisplayed();
    }

    public int booksOnPage() {
        return allVisible(books).size();
    }

    public int totalResults() {
        return Integer.parseInt(visible(totalCount).getText());
    }

    public CatalogPage goToNextPage() {
        click(nextButton);
        return this;
    }

    public String pageIndicator() {
        return visible(pageIndicator).getText();
    }

    public String firstBookTitle() {
        return allVisible(bookLinks).get(0).getAttribute("title");
    }

    public BookPage openFirstBook() {
        click(bookLinks);
        return new BookPage(driver);
    }
}
