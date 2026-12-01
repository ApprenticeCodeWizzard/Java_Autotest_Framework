package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class HomePage extends BasePage {

    @FindBy(xpath = "//a[normalize-space()='Careers']")
    private List<WebElement> careersLinks;

    @FindBy(xpath = "//a[normalize-space()='Insights']")
    private List<WebElement> insightsLinks;

    @FindBy(xpath = "//a[contains(normalize-space(), 'Code of Ethical Conduct')]")
    private WebElement ethicalConductPdfLink;

    @FindBy(tagName = "footer")
    private WebElement footer;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        openUrl(config.getEpamUrl());
        acceptCookies();
    }

    public void scrollToFooter() {
        scrollTo(footer, "Footer");
    }

    public void clickEthicalConductPdfLink() {
        click(ethicalConductPdfLink, "Code of Ethical Conduct PDF link");
    }

    public InsightsPage openInsights() {
        click(findVisible(insightsLinks, "Insights link"), "Insights link");
        InsightsPage insightsPage = new InsightsPage(driver);
        insightsPage.pauseCarouselAutoplay();
        insightsPage.acceptCookies();
        return insightsPage;
    }

    public CareersPage openCareers() {
        click(findVisible(careersLinks, "Careers link"), "Careers link");
        return new CareersPage(driver);
    }
}
