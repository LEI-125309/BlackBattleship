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
 * Page Object Class para a User Story 14 (Ranking).
 */
public class US14_RankingPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Usamos a classe exata da secção que vimos na imagem do Inspect
    @FindBy(css = ".area-ranka")
    public WebElement rankingSection;

    public US14_RankingPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void acceptCookies() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement consentBtn = shortWait.until(ExpectedConditions.presenceOfElementLocated(
                    By.cssSelector(".fc-cta-consent, button[aria-label='Consent']")));
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", consentBtn);
            shortWait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("fc-dialog-overlay")));
        } catch (Exception e) {}
    }

    /** Faz scroll até à secção do ranking. */
    public void scrollToRanking() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", rankingSection);
    }

    /** Espera e verifica se o elemento está visível. */
    public boolean isVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOf(rankingSection));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}