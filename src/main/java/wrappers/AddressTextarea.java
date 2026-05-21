package wrappers;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

@Log4j2
public class AddressTextarea {

    WebDriver driver;
    String fieldName;
    String addressLabel;
    String label;

    public AddressTextarea(WebDriver driver, String addressLabel, String label) {
        this.driver = driver;
        this.addressLabel = addressLabel;
        this.label = label;
        log.info("AddressTextarea initialized for label: '{}' in address: '{}'", label, addressLabel);
    }

    public void write(String text) {
        log.info("Writing '{}' in to '{}' in address '{}'", text, label, addressLabel);
        if (text == null || text.isEmpty()) return;

        try {
            // пробуем найти textarea по атрибутам
            org.openqa.selenium.WebElement textarea = driver.findElement(By.xpath(
                    String.format("//textarea[@name='%s' or @title='%s' or @id='%s']",
                            fieldName, fieldName, fieldName)
            ));
            textarea.sendKeys(text);
        } catch (Exception e) {
            try {
                // если не нашли — ищем после лейбла
                org.openqa.selenium.WebElement textarea = driver.findElement(By.xpath(
                        String.format("//*[contains(text(), '%s')]/following::textarea[1]", fieldName)
                ));
                textarea.sendKeys(text);
            } catch (Exception e2) {
                // если всё ещё не нашли — используем JavaScript
                org.openqa.selenium.JavascriptExecutor js =
                        (org.openqa.selenium.JavascriptExecutor) driver;
                js.executeScript(
                        "var ta = document.querySelector('textarea'); if(ta) ta.value = arguments[0];",
                        text
                );
            }
        }
    }
}
