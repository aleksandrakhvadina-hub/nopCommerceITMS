package pages;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

// наследуемся
@Log4j2
public class MainPage extends BasePage {

    public MainPage(WebDriver driver) {
        super(driver);
    }
    // Loadable Page
    @Override
    public BasePage open() {
        log.info("Opening Main page");
        driver.get("https://demo.suiteondemand.com/");
        return this;
    }
    // Loadable Page
    @Override
    public BasePage isPageOpened() {
        wait.until(ExpectedConditions.urlContains("index.php"));
        log.info("Main page is opened");
        return this;
    }
    // chain of Invocations - переход к созданию акка
    public NewAccountPage goToCreateAccount() {
        log.info("Navigating to Create Account page");
        driver.get("https://demo.suiteondemand.com/index.php?module=Accounts&action=EditView");
        return new NewAccountPage(driver);
    }
    // chain of Invocations - переход к созданию контакта
    public NewContactPage goToCreateContact() {
        log.info("Navigating to Create Contact page");
        driver.get("https://demo.suiteondemand.com/index.php?module=Contacts&action=EditView");
        return new NewContactPage(driver);
    }
}
