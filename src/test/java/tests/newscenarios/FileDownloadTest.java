package tests.newscenarios;

import framework.utils.FileDownloadHelper;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import pages.HomePage;
import tests.BaseTest;

import static framework.assertions.LoggedAssertions.assertTrue;

public class FileDownloadTest extends BaseTest {

    @ParameterizedTest(name = "File {0} is downloaded")
    @ValueSource(strings = "Code_of_Ethical_Conduct.pdf")
    void codeOfConductDownloaded(String expectedFileName) {
        HomePage homePage = new HomePage(driver);
        homePage.open();
        homePage.scrollToFooter();
        homePage.clickEthicalConductPdfLink();

        assertTrue(FileDownloadHelper.waitForDownload(downloadDir, expectedFileName),
                "File " + expectedFileName + " is downloaded");
    }
}
