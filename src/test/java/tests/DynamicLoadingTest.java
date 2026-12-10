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
import pages.DynamicLoadingPage;

@Epic("The Internet (herokuapp)")
@Feature("Dynamic loading")
public class DynamicLoadingTest extends BaseTest {

    @ParameterizedTest(name = "Example {0}: {1} appears")
    @CsvSource({
            "1, Hello World!",
            "2, Hello World!"
    })
    @Story("Text appears after loading finishes")
    @Severity(SeverityLevel.NORMAL)
    void textAppearsAfterLoading(int example, String expectedText) {
        String actualText = new DynamicLoadingPage(driver)
                .open(example)
                .start()
                .getFinishText();

        LoggedAssertions.checkEquals(expectedText, actualText, "Text after loading is \"" + expectedText + "\"");
    }
}
