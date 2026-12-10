package tests;

import framework.assertions.LoggedAssertions;
import framework.utils.FileDownloadHelper;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import pages.HomePage;

@Epic("EPAM website")
@Feature("Footer documents")
public class FileDownloadTest extends BaseTest {

    @ParameterizedTest(name = "File {0} is downloaded")
    @ValueSource(strings = "Code_of_Ethical_Conduct.pdf")
    @Story("Download the Code of Ethical Conduct")
    @Severity(SeverityLevel.NORMAL)
    void codeOfConductDownloaded(String expectedFileName) {
        HomePage homePage = new HomePage(driver);
        homePage.open();
        homePage.scrollToFooter();
        homePage.clickEthicalConductPdfLink();

        LoggedAssertions.checkTrue(FileDownloadHelper.waitForDownload(downloadDir, expectedFileName),
                "File " + expectedFileName + " is downloaded");
    }
}
