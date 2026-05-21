package pages;

import dto.Account;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import wrappers.AddressTextarea;
import wrappers.Input;
import wrappers.Select;

// наследуемся
@Log4j2
public class NewAccountPage extends BasePage {

    private static final By SAVE_BUTTON = By.id("SAVE");

    public NewAccountPage(WebDriver driver) {
        super(driver);
    }

    // Loadable Page
    @Override
    public BasePage open() {
        log.info("Opening New Account page");
        driver.get("https://demo.suiteondemand.com/index.php?module=Accounts&action=EditView");
        return this;
    }

    // Loadable Page
    @Override
    public BasePage isPageOpened() {
        wait.until(ExpectedConditions.presenceOfElementLocated(SAVE_BUTTON));
        log.info("New Account page is opened");
        return this;
    }

    // chain of Invocations
    public AccountPage addNewAccount(Account account) {
        log.info("Adding new account with name: '{}'", account.getName());
        log.info("Adding new account with name: '{}'", account.getName());
        new Input(driver, "Name").write(account.getName());
        new Input(driver, "Office Phone").write(account.getPhone());
        new Input(driver, "Fax").write(account.getFax());
        new Input(driver, "Website").write(account.getWebsite());
        new AddressTextarea(driver, "Billing Address", "Street").write(account.getStreet());
        new AddressTextarea(driver, "Shipping Address", "Street").write(account.getStreet());
        new Select(driver, "Type").select(account.getType());
        new Select(driver, "Industry").select(account.getIndustry());

        clickSave();
        log.info("Account '{}' saved", account.getName());
        return new AccountPage(driver); // возвращаем следующую страницу
    }

    public void clickSave() {
        log.info("Clicking Save button");

        // Просто ждём 2 секунды и кликаем через JS (как в оригинале, но с паузой)
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
        }

        org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", driver.findElement(By.id("SAVE")));

        log.info("Save button clicked");
    }
}
