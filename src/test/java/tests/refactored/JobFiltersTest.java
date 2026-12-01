package tests.refactored;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import pages.CareersPage;
import pages.HomePage;
import pages.JobSearchPage;
import pages.VacancyPage;
import tests.BaseTest;

import static framework.assertions.LoggedAssertions.assertEquals;
import static framework.assertions.LoggedAssertions.assertTrue;

public class JobFiltersTest extends BaseTest {

    @ParameterizedTest(name = "Location: {0}, Language: {1}")
    @CsvSource({"All available countries, Java"})
    void userCanSearchJobByCriteria(String location, String language) {
        HomePage homePage = new HomePage(driver);
        homePage.open();

        CareersPage careersPage = homePage.openCareers();
        JobSearchPage jobSearchPage = careersPage.startJobSearch();

        jobSearchPage.selectLocation(location);
        assertEquals(location, jobSearchPage.getSelectedLocation(), "Selected location is " + location);

        jobSearchPage.selectRemote();
        jobSearchPage.searchByKeyword(language);

        VacancyPage vacancyPage = jobSearchPage.openLastVacancy();
        assertTrue(vacancyPage.descriptionContainsWord(language), "Vacancy description contains " + language);
    }
}
