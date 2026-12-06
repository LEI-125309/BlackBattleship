
package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

/**
 * Page Object Class responsável pelas interações
 * com o Míssil Nuclear da User Story 12.
 *
 * @author Diego Costa - 127523
 */
public class UserStory12 {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final UserStory9 game;

    private static final String BOARD =
            "table[id^='board_ai-']";

    private final By missileButton = By.cssSelector(
            "#player_weapons button:has(img[alt='nuclear-bomb'])");

    private final By missileBadge = By.cssSelector(
            "#player_weapons button:has(img[alt='nuclear-bomb']) .badge");

    private final By selectedMissile = By.cssSelector(
            "#player_weapons button.is-selected:has(img[alt='nuclear-bomb'])");

    /**
     * Inicializa a página e reutiliza as operações da US09.
     *
     * @param driver navegador utilizado
     */
    public UserStory12(WebDriver driver) {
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
     * Obtém a quantidade de munições do Míssil Nuclear.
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
     * Procura presentes até obter o Míssil Nuclear.
     *
     * @param maxAttempts número máximo de presentes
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
     * Seleciona o Míssil Nuclear.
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
     * Verifica se uma célula ainda está livre.
     *
     * @param row linha da célula
     * @param col coluna da célula
     * @return true se a célula estiver livre
     */
    public boolean isCellAvailable(int row, int col) {
        By cell = By.cssSelector(
                BOARD + " td.cell-" + row + "-" + col);

        WebElement element = driver.findElement(cell);

        return !element.findElements(
                By.cssSelector("svg.intersection:not(.no-hit)")
        ).isEmpty();
    }

    /**
     * Calcula as 13 células da área de impacto nuclear.
     *
     * @param row linha central
     * @param col coluna central
     * @return coordenadas da área de impacto
     */
    private List<int[]> getNuclearCells(int row, int col) {

        List<int[]> cells = new ArrayList<>();

        for (int i = -2; i <= 2; i++) {
            for (int j = -2; j <= 2; j++) {

                if (Math.abs(i) + Math.abs(j) <= 2) {
                    cells.add(new int[]{
                            row + i, col + j
                    });
                }
            }
        }

        return cells;
    }

    /**
     * Conta as células livres na área de impacto nuclear.
     *
     * @param row linha central
     * @param col coluna central
     * @return quantidade de células livres
     */
    public int countAvailableNuclearCells(int row, int col) {

        int count = 0;

        for (int[] coordinate : getNuclearCells(row, col)) {
            if (isCellAvailable(coordinate[0], coordinate[1])) {
                count++;
            }
        }

        return count;
    }

    /**
     * Procura uma região com 13 células livres.
     *
     * @return coordenadas do centro da região
     */
    public int[] findAvailableNuclearArea() {

        for (int row = 2; row < 8; row++) {
            for (int col = 2; col < 8; col++) {

                if (countAvailableNuclearCells(row, col) == 13) {
                    return new int[]{row, col};
                }
            }
        }

        throw new IllegalStateException(
                "Não foi encontrada uma área com 13 células livres.");
    }

    /**
     * Dispara o Míssil Nuclear sobre a coordenada indicada.
     *
     * @param row linha central
     * @param col coluna central
     */
    public void fireMissile(int row, int col) {

        game.waitForPlayerTurn();

        By cellLocator = By.cssSelector(
                BOARD + " td.cell-" + row + "-" + col);

        WebElement cell = wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(cellLocator));

        Actions actions = new Actions(driver);

        actions.moveToElement(cell).perform();

        WebElement target = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(
                                BOARD + " td.cell-"
                                        + row + "-" + col + " .hover")));

        actions.moveToElement(target)
                .click()
                .perform();
    }

    /**
     * Aguarda pelo impacto nas 13 células esperadas.
     *
     * @param row linha central
     * @param col coluna central
     */
    public void waitForNuclearImpact(int row, int col) {
        wait.withMessage(
                        "As 13 células da área nuclear não foram atingidas.")
                .until(d ->
                        countAvailableNuclearCells(row, col) == 0);
    }

    /**
     * Aguarda pelo consumo de uma munição.
     *
     * @param previous quantidade anterior de munições
     */
    public void waitForMissileConsumption(int previous) {
        wait.withMessage(
                        "A munição do Míssil Nuclear não foi consumida.")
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
