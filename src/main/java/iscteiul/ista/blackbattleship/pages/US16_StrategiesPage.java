package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Page Object Class para a User Story 16 (Estratégias).
 */
public class US16_StrategiesPage {
    private WebDriver driver;

    // TODO: Inspecionar a página e colocar o localizador correto da secção de Estratégias
    @FindBy(xpath = "//*[contains(text(), 'Strategies') or contains(text(), 'Estratégias') or contains(text(), 'Tips')]")
    public WebElement strategiesSection;

    public US16_StrategiesPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    /** Faz scroll até à secção de Estratégias */
    public void scrollToStrategies() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", strategiesSection);
    }

    public boolean isStrategiesVisible() {
        try {
            return strategiesSection.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}