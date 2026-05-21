package tests;

import lombok.extern.log4j.Log4j2;
import dto.Account;
import dto.AccountFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.AccountPage;
import pages.LoginPage;
import pages.MainPage;
import pages.NewAccountPage;

import static org.openqa.selenium.By.name;

@Log4j2
public class NewAccountTest extends BaseTest {

    @Test
    public void checkAddNewAccount() {
        Account account = AccountFactory.getAccount("Investor", "Banking");

        log.info("Starting test: creating account '{}'", account.getName());

        loginStep.auth("will", "will");
        accountStep.createAccount(account);

        log.info("Test completed for account '{}'", account.getName());
    }
}
