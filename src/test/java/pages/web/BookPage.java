package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BookPage extends BasePage {
    private final By title = By.cssSelector(".product_main h1");
    private final By price = By.cssSelector(".product_main .price_color");
    private final By availability = By.cssSelector(".product_main .availability");
    private final By homeLink = By.cssSelector(".breadcrumb li:first-child a");

    public BookPage(WebDriver driver) {
        super(driver);
    }

    public String title() {
        return visible(title).getText();
    }

    public String price() {
        return visible(price).getText();
    }

    public String availability() {
        return visible(availability).getText();
    }

    public CatalogPage goHome() {
        click(homeLink);
        return new CatalogPage(driver);
    }
}
