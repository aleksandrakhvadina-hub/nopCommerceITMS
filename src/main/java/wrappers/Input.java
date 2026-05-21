package wrappers;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

@Log4j2
public class Input {

    WebDriver driver;
    String label;

    public Input(WebDriver driver, String label) {
        this.driver = driver;
        this.label = label;
        log.info("Input wrapper initialized for label: '{}'", label);
    }

    public void write(String text) {
        log.info("Writing '{}' in to '{}'", text, label);
        if (text == null || text.isEmpty()) return;

        driver.findElement(By.xpath(String.format(
                "//*[contains(text(), '%s')]/following::input[1]",
                label
        ))).sendKeys(text);
    }
}
