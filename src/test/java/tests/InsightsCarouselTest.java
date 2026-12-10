package tests;

import framework.assertions.LoggedAssertions;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import pages.ArticlePage;
import pages.HomePage;
import pages.InsightsPage;

@Epic("EPAM website")
@Feature("Insights")
public class InsightsCarouselTest extends BaseTest {

    @ParameterizedTest(name = "Swipe {0} times: article title matches carousel")
    @ValueSource(ints = {1, 2, 3, 4, 5})
    @Story("Carousel slide opens the matching article")
    @Severity(SeverityLevel.MINOR)
    void articleTitleMatchesCarousel(int swipes) {
        HomePage homePage = new HomePage(driver);
        homePage.open();

        InsightsPage insightsPage = homePage.openInsights();
        insightsPage.swipeCarousel(swipes);
        String carouselTitle = insightsPage.getActiveSlideTitle();

        ArticlePage articlePage = insightsPage.clickReadMore();
        String articleTitle = articlePage.getTitle();

        LoggedAssertions.checkEquals(carouselTitle, articleTitle,
                "Article title matches the carousel (" + articlePage.getUrl() + ")");
    }
}
