package pages;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class VacancyPage extends BasePage {

    @FindBy(css = "[data-testid='description-container']")
    private WebElement description;

    public VacancyPage(WebDriver driver) {
        super(driver);
    }

    public boolean descriptionContainsWord(String word) {
        String wordInLower = word.toLowerCase();
        try {
            waitFor("Vacancy description does not contain: " + word).until((WebDriver _) -> {
                String descriptionText = description.getDomProperty("textContent");
                return descriptionText != null && descriptionText.toLowerCase().contains(wordInLower);
            });
        } catch (TimeoutException e) {
            log.info("Vacancy description does not contain '{}'", word);
            return false;
        }
        log.info("Vacancy description contains '{}'", word);
        return true;
    }
}
