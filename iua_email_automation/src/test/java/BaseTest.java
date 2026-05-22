import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.WebDriverRunner;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;
import static java.time.Duration.ofSeconds;

public class BaseTest {
    private static final String BASE_URL = "https://www.i.ua/";
    @BeforeMethod
    public void setUpBrowser() {
        Configuration.browser = "firefox";
        Configuration.timeout = ofSeconds(30).toMillis();
        open(BASE_URL);

        getWebDriver()
                .manage()
                .window()
                .maximize();
    }

    @AfterMethod(alwaysRun = true)
    public void closeWebDriver() {
        WebDriverRunner.closeWebDriver();
    }
}
