package pages;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

// наследуемся
@Log4j2
public class AccountPage extends BasePage {

    private static final By ACCOUNT_NAME_LABEL = By.xpath("//*[contains(text(), 'Name')" +
            "]/ancestor::div[contains(@class, 'detail-view-row-item')]//span");
    private static final By ACCOUNT_MODULE_MARKER = By.xpath
            ("//body[contains(@class, 'module-Accounts')]");

    public AccountPage(WebDriver driver) {
        super(driver);
    }

    // Loadable Page
    @Override
    public BasePage open() {
        log.info("Opening Account page");
        return this;
    }
    // Loadable Page
    @Override
    public BasePage isPageOpened() {
        wait.until(ExpectedConditions.or(
                ExpectedConditions.presenceOfElementLocated(ACCOUNT_MODULE_MARKER),
                ExpectedConditions.presenceOfElementLocated(ACCOUNT_NAME_LABEL)
        ));
        log.info("Account page is opened");
        return this;
    }
    // получение текста поля по лейблу
    public String getFieldText(String label) {
        log.info("Getting field text for '{}'", label);
        return driver.findElement(By.xpath(
                String.format("//*[contains(text(), '%s')]" +
                        "/ancestor::div[contains(@class, 'detail-view-row-item')]//span", label)
        )).getText();
    }
    // получение имени аккаунта из заголовка
    public String getAccountName() {
        log.info("Getting account name");
        return getFieldText("Name");
    }
}