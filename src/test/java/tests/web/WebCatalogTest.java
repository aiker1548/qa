package tests.web;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.web.BookPage;
import pages.web.CatalogPage;
import utils.Config;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class WebCatalogTest {
    private WebDriver driver;
    private CatalogPage catalog;

    @BeforeClass
    public void setUpDriver() {
        WebDriverManager.chromedriver().setup();
    }

    @BeforeMethod
    public void openSite() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1400,1000");
        if (Boolean.parseBoolean(Config.get("web.headless"))) {
            options.addArguments("--headless=new");
        }
        driver = new ChromeDriver(options);
        catalog = new CatalogPage(driver).open(Config.get("web.url"));
    }

    @AfterMethod(alwaysRun = true)
    public void quit() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test(description = "Главная: заголовок, меню категорий и 20 книг")
    public void homePageShowsMainElements() {
        assertEquals(catalog.heading(), "All products");
        assertTrue(catalog.isSidebarDisplayed());
        assertEquals(catalog.booksOnPage(), 20);
        assertEquals(catalog.totalResults(), 1000);
    }

    @DataProvider
    public Object[][] categories() {
        return new Object[][]{{"Travel", 11}, {"Mystery", 32}, {"Historical Fiction", 26}};
    }

    @Test(dataProvider = "categories", description = "Переход в категорию из меню")
    public void categoryNavigationWorks(String category, int expectedTotal) {
        catalog.selectCategory(category);
        assertEquals(catalog.heading(), category);
        assertEquals(catalog.totalResults(), expectedTotal);
    }

    @Test(description = "Кнопка next открывает вторую страницу")
    public void paginationOpensNextPage() {
        String firstOnPageOne = catalog.firstBookTitle();
        catalog.goToNextPage();
        assertEquals(catalog.pageIndicator(), "Page 2 of 50");
        assertTrue(!catalog.firstBookTitle().equals(firstOnPageOne), "Список книг не изменился");
    }

    @Test(description = "Карточка книги соответствует выбранной в списке")
    public void bookCardOpens() {
        String expectedTitle = catalog.firstBookTitle();
        BookPage book = catalog.openFirstBook();
        assertEquals(book.title(), expectedTitle);
        assertTrue(book.price().startsWith("£"), "Неожиданная цена: " + book.price());
        assertTrue(book.availability().contains("In stock"));
    }

    @Test(description = "Возврат на главную по хлебным крошкам")
    public void breadcrumbReturnsHome() {
        CatalogPage home = catalog.openFirstBook().goHome();
        assertEquals(home.heading(), "All products");
    }
}
