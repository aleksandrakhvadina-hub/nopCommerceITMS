package tests;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.LoginPage;
import pages.NewAccountPage;
import step.LoginStep;
import steps.AccountStep;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Collections;

@Log4j2
public class BaseTest {

    protected WebDriver driver;
    protected step.LoginStep loginStep;
    protected AccountStep accountStep;
    protected LoginPage loginPage;

    @BeforeMethod(alwaysRun = true, description = "Настройка браузера")
    public void setUp() throws IOException {
        log.info("Setting up browser");

        ChromeOptions options = new ChromeOptions();
        HashMap<String, Object> chromePrefs = new HashMap<>();
        // отключаем предложение сохранить пароли
        chromePrefs.put("credentials_enable_service", false);
        chromePrefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", chromePrefs);
        // аргументы запуска браузера
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-infobars");
        options.addArguments("--incognito"); // запуск в режиме инкогнито

        driver = new ChromeDriver(options);
        // неявное ожидание 10 секунд
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        loginStep = new LoginStep(driver);
        accountStep = new AccountStep(driver);
        log.info("Browser setup completed");
        loginPage = new LoginPage(driver);
    }

    @AfterMethod(alwaysRun = true, description = "Закрытие браузера")
    public void tearDown() {
        log.info("Tearing down browser");
        driver.quit();
    }
}
