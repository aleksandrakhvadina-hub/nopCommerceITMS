package pages;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

@Log4j2
public class ContactPage extends BasePage {

    public ContactPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public BasePage open() {
        log.info("Opening Contact page");
        return this;
    }

    @Override
    public BasePage isPageOpened() {
        wait.until(ExpectedConditions.urlContains("module=Contacts"));
        log.info("Contact page is opened");
        return this;
    }

    public String getFieldText(String label) {
        log.info("Getting field text for '{}'", label);
        return driver.findElement(By.xpath(
                String.format("//*[contains(text(), '%s')]/ancestor::div[contains(@class, 'detail-view-row-item')]//span", label)
        )).getText();
    }

    public String getContactName() {
        log.info("Getting contact name");
        String firstName = getFieldText("First Name");
        String lastName = getFieldText("Last Name");
        return firstName + " " + lastName;
    }
}
