package tests;

import framework.assertions.LoggedAssertions;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import pages.CareersPage;
import pages.HomePage;
import pages.JobSearchPage;
import pages.VacancyPage;

@Epic("EPAM website")
@Feature("Careers")
public class JobFiltersTest extends BaseTest {

    @ParameterizedTest(name = "Location: {0}, Language: {1}")
    @CsvSource({"All available countries, Java"})
    @Story("Job search by location, remote option and keyword")
    @Severity(SeverityLevel.CRITICAL)
    void userCanSearchJobByCriteria(String location, String language) {
        HomePage homePage = new HomePage(driver);
        homePage.open();

        CareersPage careersPage = homePage.openCareers();
        JobSearchPage jobSearchPage = careersPage.startJobSearch();

        jobSearchPage.selectLocation(location);
        LoggedAssertions.checkEquals(location, jobSearchPage.getSelectedLocation(), "Selected location is " + location);

        jobSearchPage.selectRemote();
        jobSearchPage.searchByKeyword(language);

        VacancyPage vacancyPage = jobSearchPage.openLastVacancy();
        LoggedAssertions.checkTrue(vacancyPage.descriptionContainsWord(language),
                "Vacancy description contains " + language);
    }
}
