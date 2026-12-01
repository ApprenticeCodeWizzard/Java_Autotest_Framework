package tests.newscenarios;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import pages.ArticlePage;
import pages.HomePage;
import pages.InsightsPage;
import tests.BaseTest;

import static framework.assertions.LoggedAssertions.assertEquals;

public class InsightsCarouselTest extends BaseTest {

    @ParameterizedTest(name = "Swipe {0} times: article title matches carousel")
    @ValueSource(ints = {1, 2, 3, 4, 5})
    void articleTitleMatchesCarousel(int swipes) {
        HomePage homePage = new HomePage(driver);
        homePage.open();

        InsightsPage insightsPage = homePage.openInsights();
        insightsPage.swipeCarousel(swipes);
        String carouselTitle = insightsPage.getActiveSlideTitle();

        ArticlePage articlePage = insightsPage.clickReadMore();
        String articleTitle = articlePage.getTitle();

        assertEquals(carouselTitle, articleTitle,
                "Article title matches the carousel (" + articlePage.getUrl() + ")");
    }
}
