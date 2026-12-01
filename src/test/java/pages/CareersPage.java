package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class CareersPage extends BasePage {

    @FindBy(xpath = "//a[contains(., 'Start Your Search Here')]")
    private List<WebElement> startSearchButtons;

    public CareersPage(WebDriver driver) {
        super(driver);
    }

    public JobSearchPage startJobSearch() {
        click(findVisible(startSearchButtons, "Start Your Search Here button"), "Start Your Search Here button");
        JobSearchPage jobSearchPage = new JobSearchPage(driver);
        jobSearchPage.acceptCookies();
        return jobSearchPage;
    }
}
