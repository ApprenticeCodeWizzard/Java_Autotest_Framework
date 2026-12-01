package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DynamicLoadingPage extends BasePage {

    private static final String PATH = "dynamic_loading/";

    @FindBy(css = "#start button")
    private WebElement startButton;

    @FindBy(id = "loading")
    private WebElement loadingIndicator;

    @FindBy(css = "#finish h4")
    private WebElement finishText;

    public DynamicLoadingPage(WebDriver driver) {
        super(driver);
    }

    public DynamicLoadingPage open(int example) {
        openUrl(config.getHerokuappUrl() + PATH + example);
        return this;
    }

    public DynamicLoadingPage start() {
        click(startButton, "Start button");
        waitUntilInvisible(loadingIndicator, "Loading indicator");
        return this;
    }

    public String getFinishText() {
        return getText(finishText, "Finish text");
    }
}
