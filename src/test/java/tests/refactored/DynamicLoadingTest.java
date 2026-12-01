package tests.refactored;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import pages.DynamicLoadingPage;
import tests.BaseTest;

import static framework.assertions.LoggedAssertions.assertEquals;

public class DynamicLoadingTest extends BaseTest {

    @ParameterizedTest(name = "Example {0}: {1} appears")
    @CsvSource({
            "1, Hello World!",
            "2, Hello World!"
    })
    void textAppearsAfterLoading(int example, String expectedText) {
        String actualText = new DynamicLoadingPage(driver)
                .open(example)
                .start()
                .getFinishText();

        assertEquals(expectedText, actualText, "Text after loading is \"" + expectedText + "\"");
    }
}
