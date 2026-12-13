package pages;

import framework.config.ConfigurationManager;
import io.qameta.allure.Allure;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.List;

public abstract class BasePage {

    private static final int MAX_SCROLL_ATTEMPTS = 5;
    private static final int DRAG_STEPS = 4;

    protected final WebDriver driver;
    protected final ConfigurationManager config;
    protected final Logger log;

    @FindBy(id = "onetrust-accept-btn-handler")
    private WebElement acceptCookiesButton;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.config = ConfigurationManager.getInstance();
        this.log = LoggerFactory.getLogger(getClass());
        PageFactory.initElements(driver, this);
    }

    public void acceptCookies() {
        try {
            waitFor("Cookie banner did not appear", config.getCookieBannerTimeout())
                    .until(ExpectedConditions.elementToBeClickable(acceptCookiesButton));
        } catch (TimeoutException e) {
            log.info("Cookie banner did not appear, nothing to accept");
            return;
        }
        click(acceptCookiesButton, "Accept cookies button");
        waitUntilInvisible(acceptCookiesButton, "Cookie banner");
    }

    protected void openUrl(String url) {
        step("Open " + url, () -> driver.get(url));
    }

    protected void click(WebElement element, String elementName) {
        step("Click " + elementName, () -> waitFor(elementName + " was not clickable")
                .ignoring(ElementNotInteractableException.class)
                .until((WebDriver _) -> {
                    element.click();
                    return true;
                }));
    }

    protected void clickFirstVisible(List<WebElement> elements, String elementName) {
        click(findVisible(elements, elementName), elementName);
    }

    protected void type(WebElement element, String text, String elementName) {
        step("Type '" + text + "' into " + elementName, () -> waitFor(elementName + " did not accept input")
                .ignoring(ElementNotInteractableException.class)
                .until((WebDriver _) -> {
                    element.sendKeys(text);
                    return true;
                }));
    }

    protected String getText(WebElement element, String elementName) {
        return stepWithResult("Read text of " + elementName, () -> {
            WebElement visibleElement = waitUntilVisible(element, elementName);
            String text = normalizeText(visibleElement.getText());
            log.info("{} text: '{}'", elementName, text);
            return text;
        });
    }

    protected void hover(WebElement element, String elementName) {
        step("Hover over " + elementName, () -> new Actions(driver).moveToElement(element).perform());
    }

    protected void scrollTo(WebElement element, String elementName) {
        step("Scroll to " + elementName, () -> {
            Point previousPosition = null;
            for (int attempt = 1; attempt <= MAX_SCROLL_ATTEMPTS; attempt++) {
                scrollIntoCenter(element);
                Point currentPosition = element.getLocation();
                if (currentPosition.equals(previousPosition)) {
                    return;
                }
                previousPosition = currentPosition;
            }
            throw new IllegalStateException("Could not scroll to " + elementName);
        });
    }

    protected void dragHorizontally(WebElement element, int offset, String elementName) {
        step("Drag " + elementName + " by " + offset + "px", () -> {
            int stepDistance = offset / DRAG_STEPS;
            Actions drag = new Actions(driver).clickAndHold(element);
            for (int dragStep = 1; dragStep <= DRAG_STEPS; dragStep++) {
                drag.moveByOffset(stepDistance, 0);
            }
            drag.release().perform();
        });
    }

    protected String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    protected WebElement waitUntilVisible(WebElement element, String elementName) {
        return waitFor(elementName + " is not visible")
                .until(ExpectedConditions.visibilityOf(element));
    }

    protected void waitUntilInvisible(WebElement element, String elementName) {
        waitFor(elementName + " did not disappear")
                .until(ExpectedConditions.invisibilityOf(element));
    }

    protected WebElement findVisible(List<WebElement> elements, String elementName) {
        return waitFor("Visible element not found: " + elementName).until((WebDriver _) -> {
            for (WebElement element : elements) {
                if (element.isDisplayed()) {
                    return element;
                }
            }
            return null;
        });
    }

    protected FluentWait<WebDriver> waitFor(String errorMessage) {
        return waitFor(errorMessage, config.getExplicitTimeout());
    }

    protected FluentWait<WebDriver> waitFor(String errorMessage, Duration timeout) {
        return new WebDriverWait(driver, timeout)
                .ignoring(StaleElementReferenceException.class)
                .withMessage(errorMessage);
    }

    protected String normalizeText(String text) {
        String withRegularSpaces = text.replace('\u00A0', ' ');
        return withRegularSpaces.replaceAll("\\s+", " ").trim();
    }

    private void scrollIntoCenter(WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center', inline: 'nearest', behavior: 'instant'});", element);
    }

    private void step(String description, Allure.ThrowableRunnableVoid action) {
        log.info(description);
        Allure.step(description, action);
    }

    private <T> T stepWithResult(String description, Allure.ThrowableRunnable<T> action) {
        log.info(description);
        return Allure.step(description, action);
    }
}
