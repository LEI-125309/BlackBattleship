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
import org.openqa.selenium.JavascriptExecutor;
import java.util.List;

/**
 * Page Object Class para a User Story 13 (Míssil Simples).
 * Contém os localizadores e as interações com os elementos da página do jogo.
 */
public class US13_SimpleMissilePage {

    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(css = ".w-100:nth-child(2) > .btn .flex-grow-1")
    public WebElement playVsRobotButton;

    @FindBy(xpath = "//button[.//img[@alt='missile']]")
    public WebElement simpleMissileButton;

    @FindBy(css = ".btn-danger")
    public WebElement leaveGameButton;

    /**
     * Construtor da Page Object.
     * @param driver O WebDriver atual.
     */
    public US13_SimpleMissilePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    /**
     * Aceita a janela de cookies (Consent) caso esta apareça.
     * Utiliza o JavascriptExecutor para forçar o clique caso haja sobreposição.
     */
    public void acceptCookies() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
            // Procura o botão pelo nome da classe padrão do Google Consent (fc-cta-consent)
            // ou qualquer botão que contenha o texto "Consent" num span.
            WebElement consentBtn = shortWait.until(ExpectedConditions.presenceOfElementLocated(
                    By.cssSelector(".fc-cta-consent, button[aria-label='Consent']")));

            // Usa JavaScript para clicar, evitando o erro de interceção
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", consentBtn);
            System.out.println("Cookies aceites com JavaScript.");

            // Espera que a janela de cookies desapareça do ecrã
            shortWait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("fc-dialog-overlay")));

        } catch (Exception e) {
            System.out.println("Banner de cookies não encontrado ou já foi aceite.");
        }
    }

    /**
     * Preenche o nickname na janela "Who are you?" e clica em Continue.
     * @param nickname O nome a atribuir ao jogador.
     */
    public void fillNickname(String nickname) {
        try {
            WebElement nicknameInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("input[placeholder='Nickname']")));
            nicknameInput.sendKeys(nickname);

            WebElement continueBtn = driver.findElement(By.xpath("//button[contains(text(), 'Continue')]"));
            continueBtn.click();
        } catch (Exception e) {
            System.out.println("Janela de nickname não apareceu ou já estava preenchida.");
        }
    }

    public void clickPlayVsRobot() {
        playVsRobotButton.click();
    }

    public void selectSimpleMissile() {
        simpleMissileButton.click();
    }

    /**
     * Dispara a arma selecionada.
     * Procura a célula do tabuleiro dinamicamente através do padrão de classe 'cell-X-Y'
     * e usa JavascriptExecutor para forçar o clique, evitando problemas de interceção.
     */
    public void fireMissile() {
        try {
            // Espera até que pelo menos uma célula do tabuleiro apareça no DOM
            wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("td[class*='cell-']")));

            // Vai buscar todas as células do tabuleiro
            List<WebElement> cells = driver.findElements(By.cssSelector("td[class*='cell-']"));

            if (cells.isEmpty()) {
                throw new RuntimeException("Não foi possível encontrar as células do tabuleiro.");
            }

            // Escolhe a primeira célula (podes mudar o índice para disparar noutra posição, ex: cells.get(5))
            WebElement targetCell = cells.get(0);

            // Força o clique via JavaScript (funciona muito bem com SVGs e Angular)
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", targetCell);

            System.out.println("Míssil disparado com sucesso na célula!");

        } catch (Exception e) {
            System.out.println("Erro ao disparar: " + e.getMessage());
        }
    }

    public void leaveGame() {
        leaveGameButton.click();
    }
}