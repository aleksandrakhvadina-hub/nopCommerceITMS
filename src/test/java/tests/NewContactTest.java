package tests;

import dto.ContactFactory;
import lombok.extern.log4j.Log4j2;
import dto.Contact;
import org.testng.annotations.Test;
import pages.ContactPage;
import pages.LoginPage;
import pages.MainPage;
import pages.NewContactPage;

@Log4j2
public class NewContactTest extends BaseTest {

    @Test
    public void checkAddNewContact() {
        log.info("Starting test: checkAddNewContact");

        Contact contact = ContactFactory.getContact("Manager", "Web");
        log.info("Creating contact: '{} {}'", contact.getFirstName(), contact.getLastName());

        // Chain of Invocations + Loadable Page
        ContactPage contactPage = (ContactPage) ((NewContactPage) ((MainPage) ((LoginPage) loginPage
                .open()
                .isPageOpened())
                .login("will", "will")
                .isPageOpened())
                .goToCreateContact()
                .isPageOpened())
                .addContact(contact);

        contactPage.isPageOpened();

        log.info("Test checkAddNewContact completed");
    }
}