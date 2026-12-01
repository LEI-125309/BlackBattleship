package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * Page Object Class para a User Story 15 (Regras).
 * Contém os localizadores e interações para a secção de regras do jogo.
 */
public class US15_RulesPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Procura o título <h2> que contém "Rules of Battleship" (baseado na imagem do Inspect)
    @FindBy(xpath = "//h2[contains(text(), 'Rules of Battleship')]")
    public WebElement rulesSection;

    /**
     * Construtor da Page Object.
     * @param driver O WebDriver atual.
     */
    public US15_RulesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    /**
     * Aceita a janela de cookies (Consent) caso esta apareça.
     */
    public void acceptCookies() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement consentBtn = shortWait.until(ExpectedConditions.presenceOfElementLocated(
                    By.cssSelector(".fc-cta-consent, button[aria-label='Consent']")));
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", consentBtn);
            shortWait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("fc-dialog-overlay")));
        } catch (Exception e) {
            // Se a janela não aparecer, o teste continua normalmente
        }
    }

    /**
     * Faz scroll até à secção de Regras.
     */
    public void scrollToRules() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", rulesSection);
    }

    /**
     * Verifica se a secção de regras está visível.
     * @return true se visível, false caso contrário.
     */
    public boolean isVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOf(rulesSection));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}