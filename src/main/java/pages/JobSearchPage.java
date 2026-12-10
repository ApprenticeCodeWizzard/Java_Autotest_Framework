package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class JobSearchPage extends BasePage {

    @FindBy(css = "[role='status']")
    private WebElement resultsStatus;

    @FindBy(css = "[data-testid='country-dropdown'] .dropdown__control")
    private List<WebElement> countryDropdowns;

    @FindBy(css = "[data-testid='country-dropdown'] input")
    private WebElement countryInput;

    @FindBy(css = "[role='option']")
    private List<WebElement> countryOptions;

    @FindBy(css = "[data-testid='dropdown-value']")
    private List<WebElement> selectedCountryValues;

    @FindBy(xpath = "//label[normalize-space()='Remote']")
    private List<WebElement> remoteLabels;

    @FindBy(css = "input[data-testid='search-input']")
    private List<WebElement> searchInputs;

    @FindBy(css = "button[name='submit_search_box_button']")
    private List<WebElement> searchButtons;

    @FindBy(css = "a[data-testid='job-card-link']")
    private List<WebElement> jobCards;

    public JobSearchPage(WebDriver driver) {
        super(driver);
    }

    public void selectLocation(String location) {
        click(findVisible(countryDropdowns, "Country dropdown"), "Country dropdown");
        type(countryInput, location, "Country input");
        click(findVisibleOption(location), "Location option '" + location + "'");
    }

    public String getSelectedLocation() {
        return getText(findVisible(selectedCountryValues, "Selected location"), "Selected location");
    }

    public void selectRemote() {
        clickAndWaitForResults(findVisible(remoteLabels, "Remote filter"), "Remote filter");
    }

    public void searchByKeyword(String keyword) {
        type(findVisible(searchInputs, "Search input"), keyword, "Search input");
        clickAndWaitForResults(findVisible(searchButtons, "Search button"), "Search button");
    }

    public VacancyPage openLastVacancy() {
        waitFor("No vacancies found")
                .until((WebDriver _) -> !jobCards.isEmpty());
        WebElement lastJob = jobCards.getLast();
        scrollTo(lastJob, "Last vacancy card");
        click(lastJob, "Last vacancy card");
        return new VacancyPage(driver);
    }

    private WebElement findVisibleOption(String text) {
        return waitFor("Location not found in the list: " + text).until((WebDriver _) -> {
            for (WebElement option : countryOptions) {
                if (option.isDisplayed() && normalizeText(option.getText()).equals(text)) {
                    return option;
                }
            }
            return null;
        });
    }

    private void clickAndWaitForResults(WebElement element, String elementName) {
        String statusBefore = resultsStatus.getText();
        click(element, elementName);
        waitFor("The vacancy list did not update after clicking " + elementName)
                .until((WebDriver _) -> !resultsStatus.getText().equals(statusBefore));
    }
}
