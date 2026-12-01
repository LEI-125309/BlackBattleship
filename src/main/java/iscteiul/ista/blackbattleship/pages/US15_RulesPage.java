package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Page Object Class para a User Story 15 (Regras do Jogo).
 */
public class US15_RulesPage {
    private WebDriver driver;

    // TODO: Inspecionar a página e colocar o localizador correto da secção de Regras
    @FindBy(xpath = "//*[contains(text(), 'Rules') or contains(text(), 'Regras')]")
    public WebElement rulesSection;

    public US15_RulesPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    /** Faz scroll até à secção de Regras */
    public void scrollToRules() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", rulesSection);
    }

    public String getRulesText() {
        return rulesSection.getText();
    }
}