
package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

/**
 * Page Object Class responsável pelas interações
 * com a Chuva de Mísseis da User Story 11.
 *
 * @author Diego Costa - 127523
 */
public class UserStory11 {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final UserStory9 game;

    private final By missileButton = By.cssSelector(
            "#player_weapons button:has(img[alt='fragment-bomb'])");

    private final By missileBadge = By.cssSelector(
            "#player_weapons button:has(img[alt='fragment-bomb']) .badge");

    private final By selectedMissile = By.cssSelector(
            "#player_weapons button.is-selected:has(img[alt='fragment-bomb'])");

    /**
     * Inicializa a página e reutiliza as operações da US09.
     *
     * @param driver navegador utilizado
     */
    public UserStory11(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.wait.ignoring(StaleElementReferenceException.class);

        this.game = new UserStory9(driver);
    }

    /**
     * Inicia uma partida contra o robot.
     *
     * @param nickname nome do jogador
     */
    public void startGame(String nickname) {
        game.startGame(nickname);
    }

    /**
     * Obtém a quantidade de munições da Chuva de Mísseis.
     *
     * @return quantidade de munições disponíveis
     */
    public int getMissileAmmunition() {
        return wait.until(d -> {
            String text = d.findElement(missileBadge)
                    .getDomProperty("textContent");

            if (text == null || text.isBlank()) {
                return null;
            }

            return Integer.parseInt(text.trim());
        });
    }

    /**
     * Procura presentes até obter a Chuva de Mísseis.
     *
     * @param maxAttempts número máximo de presentes a recolher
     * @return true se existirem munições disponíveis
     */
    public boolean obtainMissile(int maxAttempts) {

        for (int i = 0; i < maxAttempts; i++) {

            if (getMissileAmmunition() > 0) {
                return true;
            }

            if (!game.searchForGift(50)) {
                return false;
            }

            int previous = game.getTotalAmmunition();

            game.collectGift();
            game.waitForAmmunitionIncrease(previous);
        }

        return getMissileAmmunition() > 0;
    }

    /**
     * Seleciona a Chuva de Mísseis.
     */
    public void selectMissile() {
        game.waitForPlayerTurn();

        wait.until(ExpectedConditions
                        .elementToBeClickable(missileButton))
                .click();

        wait.until(ExpectedConditions
                .visibilityOfElementLocated(selectedMissile));
    }

    /**
     * Obtém o número de células livres do tabuleiro adversário.
     *
     * @return quantidade de células livres
     */
    public int getAvailableCellsCount() {
        return game.getAvailableCellsCount();
    }

    /**
     * Dispara a Chuva de Mísseis.
     */
    public void fireMissile() {
        game.fireAtAvailableCell();
    }

    /**
     * Aguarda pelo impacto em múltiplas células.
     *
     * @param previousCells quantidade inicial de células livres
     */
    public void waitForMissileImpact(int previousCells) {
        wait.withMessage(
                        "A Chuva de Mísseis não atingiu múltiplas células.")
                .until(d -> {
                    int currentCells = getAvailableCellsCount();

                    return currentCells > 0
                            && previousCells - currentCells > 1;
                });
    }

    /**
     * Aguarda pelo consumo de uma munição.
     *
     * @param previous quantidade anterior de munições
     */
    public void waitForMissileConsumption(int previous) {
        wait.withMessage(
                        "A munição da Chuva de Mísseis não foi consumida.")
                .until(d -> {
                    String text = d.findElement(missileBadge)
                            .getDomProperty("textContent");

                    return text != null
                            && !text.isBlank()
                            && Integer.parseInt(text.trim())
                            == previous - 1;
                });
    }
}
