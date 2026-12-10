package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class InsightsPage extends BasePage {

    private static final int SWIPE_DISTANCE = -400;
    private static final int ALIGNMENT_TOLERANCE_PX = 1;

    private static final String TOP_CAROUSEL = "(//div[contains(@class, 'slider-ui-23__owl-root')])[1]";
    private static final String ACTIVE_SLIDE = TOP_CAROUSEL
            + "//div[contains(@class, 'owl-item') and contains(@class, 'active')]";

    @FindBy(xpath = TOP_CAROUSEL)
    private WebElement carousel;

    @FindBy(xpath = ACTIVE_SLIDE)
    private WebElement activeSlide;

    @FindBy(xpath = ACTIVE_SLIDE + "//div[contains(@class, 'text-ui-23')]")
    private WebElement activeSlideTitle;

    @FindBy(xpath = ACTIVE_SLIDE + "//a[contains(@class, 'slider-cta-link')]")
    private WebElement activeSlideLink;

    public InsightsPage(WebDriver driver) {
        super(driver);
    }

    public void pauseCarouselAutoplay() {
        waitUntilVisible(carousel, "Carousel");
        hover(carousel, "Carousel");
    }

    public void swipeCarousel(int times) {
        for (int swipe = 1; swipe <= times; swipe++) {
            String titleBefore = getActiveSlideTitle();
            dragHorizontally(activeSlide, SWIPE_DISTANCE, "Active carousel slide");
            waitFor("Carousel did not move after swipe " + swipe)
                    .until((WebDriver _) -> !readActiveSlideTitle().equals(titleBefore));
            waitFor("Carousel animation did not finish after swipe " + swipe)
                    .until((WebDriver _) -> isActiveSlideAligned());
        }
    }

    public String getActiveSlideTitle() {
        return getText(activeSlideTitle, "Active slide title");
    }

    public ArticlePage clickReadMore() {
        click(activeSlideLink, "Read More link");
        return new ArticlePage(driver);
    }

    private String readActiveSlideTitle() {
        return normalizeText(activeSlideTitle.getText());
    }

    private boolean isActiveSlideAligned() {
        int slideLeft = activeSlide.getLocation().getX();
        int carouselLeft = carousel.getLocation().getX();
        return Math.abs(slideLeft - carouselLeft) <= ALIGNMENT_TOLERANCE_PX;
    }
}
