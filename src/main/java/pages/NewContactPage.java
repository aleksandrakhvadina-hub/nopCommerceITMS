package pages;

import lombok.extern.log4j.Log4j2;
import dto.Contact;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import wrappers.AddressTextarea;
import wrappers.Input;
import wrappers.Select;

import java.time.Duration;

@Log4j2
public class NewContactPage extends BasePage {

    public NewContactPage(WebDriver driver) {
        super(driver);
    }
    @Override
    public BasePage open() {
        log.info("NewContactPage initialized");
        driver.get("https://demo.suiteondemand.com/index.php?module=Contacts&action=EditView");
        return this;
    }
    @Override
    public BasePage isPageOpened() {
        log.info("New Contact page is opened");
        return this;
    }
    public ContactPage addContact(Contact contact) {
        log.info("Adding new contact: '{}' '{}'", contact.getFirstName(), contact.getLastName());
        new Input(driver, "First Name").write(contact.getFirstName());
        new Input(driver, "Last Name").write(contact.getLastName());

        if (!contact.getLeadSource().isEmpty()) {
            log.info("Setting Lead Source: '{}'", contact.getLeadSource());
            new Select(driver, "Lead Source").select(contact.getLeadSource());
        }
        if (!contact.getDescription().isEmpty()) {
            log.info("Setting Description: '{}'", contact.getDescription());
            new AddressTextarea(driver, "Description", "Description")
                    .write(contact.getDescription());
        }
        clickSave();
        log.info("Contact '{}' '{}' saved", contact.getFirstName(), contact.getLastName());
        return new ContactPage(driver);
    }
    public void clickSave() {
        log.info("Clicking Save button");
        org.openqa.selenium.JavascriptExecutor js =
                (org.openqa.selenium.JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();",
                driver.findElement(By.id("SAVE")));
    }
}
