
package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class HistoryPage {

    private WebDriver driver;

    public HistoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isHistoryVisible() {
        List<WebElement> elements = driver.findElements(
                By.xpath(
                        "//*[contains(translate(normalize-space(.), " +
                                "'ABCDEFGHIJKLMNOPQRSTUVWXYZ', " +
                                "'abcdefghijklmnopqrstuvwxyz'), 'history') " +
                                "or contains(translate(normalize-space(.), " +
                                "'ABCDEFGHIJKLMNOPQRSTUVWXYZ', " +
                                "'abcdefghijklmnopqrstuvwxyz'), 'histórico')]"
                )
        );

        return elements.stream().anyMatch(WebElement::isDisplayed);
    }
}
