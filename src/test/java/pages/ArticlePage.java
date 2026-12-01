package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ArticlePage extends BasePage {

    @FindBy(tagName = "h1")
    private WebElement title;

    public ArticlePage(WebDriver driver) {
        super(driver);
    }

    public String getTitle() {
        return getText(title, "Article title");
    }

    public String getUrl() {
        return getCurrentUrl();
    }
}
