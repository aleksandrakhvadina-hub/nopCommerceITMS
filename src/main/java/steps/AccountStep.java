package steps;

import lombok.extern.log4j.Log4j2;
import dto.Account;
import org.openqa.selenium.WebDriver;
import pages.NewAccountPage;

@Log4j2
public class AccountStep {

    WebDriver driver;
    NewAccountPage newAccountPage;

    public AccountStep(WebDriver driver) {
        this.driver = driver;
        newAccountPage = new NewAccountPage(driver);
        log.info("AccountStep initialized");
    }

    public void createAccount(Account account) {
        log.info("Creating account: '{}'", account.getName());
        newAccountPage.open();
        newAccountPage.addNewAccount(account);
        log.info("Account '{}' created", account.getName());
    }
}
