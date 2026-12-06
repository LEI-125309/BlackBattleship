package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.List;

/**
 * Page Object Class responsável pelas interações
 * com o Míssil Grande da User Story 10.
 *
 * @author Diego Costa - 127523
 */
public class UserStory10 {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final UserStory9 game;

    private static final String BOARD =
            "table[id^='board_ai-']";

    private final By missileButton = By.cssSelector(
            "#player_weapons button:has(img[alt='missile'])");

    private final By missileBadge = By.cssSelector(
            "#player_weapons button:has(img[alt='missile']) .badge");

    private final By selectedMissile = By.cssSelector(
            "#player_weapons button.is-selected:has(img[alt='missile'])");

    /**
     * Inicializa a página e reutiliza as operações da US09.
     *
     * @param driver navegador utilizado
     */
    public UserStory10(WebDriver driver) {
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
     * Obtém a quantidade de munições do Míssil Grande.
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
     * Procura presentes até obter munições do Míssil Grande.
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
     * Seleciona o Míssil Grande.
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
     * Verifica se uma célula ainda não foi atingida.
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
     * Obtém as coordenadas das cinco células da cruz.
     *
     * @param row linha central
     * @param col coluna central
     * @return coordenadas da área de impacto
     */
    private List<int[]> getCrossCells(int row, int col) {
        return List.of(
                new int[]{row, col},
                new int[]{row - 1, col},
                new int[]{row + 1, col},
                new int[]{row, col - 1},
                new int[]{row, col + 1}
        );
    }

    /**
     * Conta as células livres na área da cruz.
     *
     * @param row linha central
     * @param col coluna central
     * @return número de células livres
     */
    public int countAvailableCrossCells(int row, int col) {
        int count = 0;

        for (int[] coordinate : getCrossCells(row, col)) {
            if (isCellAvailable(coordinate[0], coordinate[1])) {
                count++;
            }
        }

        return count;
    }

    /**
     * Procura uma área em cruz com cinco células livres.
     *
     * @return coordenadas do centro da cruz
     */
    public int[] findAvailableCross() {

        for (int row = 1; row < 9; row++) {
            for (int col = 1; col < 9; col++) {

                if (countAvailableCrossCells(row, col) == 5) {
                    return new int[]{row, col};
                }
            }
        }

        throw new IllegalStateException(
                "Não foi encontrada uma cruz com cinco células livres.");
    }

    /**
     * Dispara o Míssil Grande sobre a coordenada indicada.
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
     * Aguarda pela atualização das cinco células atingidas.
     *
     * @param row linha central
     * @param col coluna central
     */
    public void waitForCrossImpact(int row, int col) {
        wait.withMessage(
                        "As cinco células da cruz não foram atingidas.")
                .until(d ->
                        countAvailableCrossCells(row, col) == 0);
    }

    /**
     * Aguarda pelo consumo de uma munição.
     *
     * @param previous quantidade anterior de munições
     */
    public void waitForMissileConsumption(int previous) {
        wait.withMessage(
                        "A munição do Míssil Grande não foi consumida.")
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
