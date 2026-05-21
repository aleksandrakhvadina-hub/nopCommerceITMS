package step;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;

@Log4j2
public class LoginStep {

    WebDriver driver;
    LoginPage loginPage;

    public LoginStep(WebDriver driver) {
        this.driver = driver;
        loginPage = new LoginPage(driver);
        log.info("LoginStep initialized");
    }

    public void auth(String user, String password) {
        log.info("Authenticating user: '{}'", user);
        loginPage.open();
        loginPage.login(user, password);
        log.info("Authentication completed for user: '{}'", user);
    }
}
