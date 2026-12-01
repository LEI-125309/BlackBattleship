package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Page Object Class para a User Story 14 (Ranking Geral).
 */
public class US14_RankingPage {
    private WebDriver driver;

    // TODO: Inspecionar a página e colocar o localizador correto da secção de Ranking
    // Exemplo: @FindBy(id = "ranking-section") ou @FindBy(xpath = "//h2[contains(text(), 'Ranking')]")
    @FindBy(xpath = "//*[contains(text(), 'Ranking')]")
    public WebElement rankingSection;

    public US14_RankingPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    /** Faz scroll até à secção de Ranking para garantir que fica visível */
    public void scrollToRanking() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", rankingSection);
    }

    public boolean isRankingVisible() {
        try {
            return rankingSection.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}