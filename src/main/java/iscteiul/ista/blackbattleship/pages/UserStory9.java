package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Page Object Class responsável pelas interações
 * relacionadas com os presentes da User Story 09.
 *
 * @author Diego Costa - 127523
 */
public class UserStory9 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Tabuleiro do adversário
    private final By opponentBoard =
            By.cssSelector("table[id^='board_ai-']");

    /**
     * Células por tentar: o td cujo svg.intersection interno
     * ainda NÃO tem a classe no-hit.
     *
     * Usa :has() para selecionar o td diretamente num único
     * passo, evitando guardar WebElement intermédios que
     * ficam stale com o re-render do Angular.
     */
    private final By untriedCells = By.cssSelector(
            "table[id^='board_ai-'] td:has(svg.intersection:not(.no-hit))");

    // Marcador de presente
    private final By giftLocator =
            By.cssSelector("table[id^='board_ai-'] .fa-question");

    // Munições especiais
    private final By ammunitionBadges =
            By.cssSelector("#player_weapons .badge");

    // Indicador de turno
    private final By attackText =
            By.cssSelector(".attack-text");

    /**
     * Inicializa a página e o tempo de espera.
     * O wait ignora StaleElementReferenceException para
     * tolerar o re-render do Angular entre leituras.
     *
     * @param driver navegador utilizado no teste
     */
    public UserStory9(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        // Chamado em linha separada para manter o tipo WebDriverWait
        this.wait.ignoring(StaleElementReferenceException.class);
    }

    /**
     * Abre a página da Batalha Naval e inicia
     * uma partida contra o robot.
     *
     * @param nickname nome do jogador
     */
    public void startGame(String nickname) {
        driver.get("https://papergames.io/en/battleship");

        HomePage homePage = new HomePage(driver);

        homePage.handleCookies();
        homePage.clickPlayVsRobot();
        homePage.enterNickname(nickname);

        wait.until(d -> d.findElement(
                By.id("player_weapons")).isDisplayed());

        wait.until(d -> d.findElement(
                opponentBoard).isDisplayed());
    }

    /**
     * Verifica se existe um presente visível
     * no tabuleiro do adversário.
     *
     * @return true se existir um presente visível
     */
    public boolean isGiftPresent() {
        try {
            return driver.findElements(giftLocator)
                    .stream()
                    .anyMatch(WebElement::isDisplayed);
        } catch (StaleElementReferenceException e) {
            return false;
        }
    }

    /**
     * Aguarda pelo turno do jogador e clica
     * sobre um presente visível no tabuleiro.
     */
    public void collectGift() {
        waitForPlayerTurn();

        // Usamos a verificação booleana para evitar o warning de @NullMarked
        wait.until(d -> !d.findElements(giftLocator)
                .stream()
                .filter(WebElement::isDisplayed)
                .filter(WebElement::isEnabled)
                .collect(Collectors.toList())
                .isEmpty());

        WebElement gift = driver.findElements(giftLocator)
                .stream()
                .filter(WebElement::isDisplayed)
                .filter(WebElement::isEnabled)
                .findFirst()
                .orElseThrow();

        try {
            gift.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].click();", gift);
        }
    }

    /**
     * Calcula o total de munições das armas especiais.
     *
     * @return total de munições especiais
     */
    public int getTotalAmmunition() {
        try {
            return driver.findElements(ammunitionBadges)
                    .stream()
                    .map(element -> {
                        String text = element.getDomProperty("textContent");
                        return text != null ? text.trim() : "";
                    })
                    .filter(value -> !value.isEmpty())
                    .mapToInt(Integer::parseInt)
                    .sum();
        } catch (StaleElementReferenceException e) {
            return -1;
        }
    }

    /**
     * Devolve as células por tentar no tabuleiro do adversário.
     * Numa única query CSS, sem referências intermédias.
     *
     * @return lista de células por tentar
     */
    private List<WebElement> getUntriedCells() {
        try {
            return driver.findElements(untriedCells)
                    .stream()
                    .filter(WebElement::isDisplayed)
                    .collect(Collectors.toList());
        } catch (StaleElementReferenceException e) {
            // Re-render a meio; a próxima tentativa apanha o novo DOM.
            return List.of();
        }
    }

    /**
     * Obtém o número de células por tentar.
     *
     * @return número de células ainda não atingidas
     */
    public int getAvailableCellsCount() {
        return getUntriedCells().size();
    }

    /**
     * Verifica se é o turno do jogador.
     *
     * @return true se o jogador puder atacar
     */
    public boolean isPlayerTurn() {
        try {
            return driver.findElements(attackText)
                    .stream()
                    .anyMatch(element -> {
                        String text = element.getText();
                        return element.isDisplayed()
                                && text != null
                                && text.trim().equals("Attack your opponent!");
                    });
        } catch (StaleElementReferenceException e) {
            return false;
        }
    }

    /**
     * Aguarda até que seja o turno do jogador.
     */
    public void waitForPlayerTurn() {
        wait.until(d -> isPlayerTurn());
    }

    /**
     * Aguarda pelo turno do jogador, seleciona uma célula
     * por tentar e dispara sobre ela.
     *
     * O clique é feito no overlay .target que o próprio
     * jogo coloca dentro do td. Toda a lógica é repetida
     * pelo WebDriverWait caso o Angular re-renderize
     * (StaleElementReferenceException é ignorada).
     */
    public void fireAtAvailableCell() {
        waitForPlayerTurn();

        int cellsBefore = getAvailableCellsCount();
        System.out.println("Células livres antes: " + cellsBefore);

        // 1) Tentar disparar, repetindo se o DOM ficar stale.
        wait.withMessage("Não foi possível efetuar o disparo.")
                .until(d -> tryFireOnce());

        // 2) Confirmar que o disparo foi registado:
        //    o número de células por tentar diminuiu,
        //    OU já não é o turno do jogador.
        wait.withMessage("O tabuleiro não registou o disparo.")
                .until(d -> !isPlayerTurn()
                        || getAvailableCellsCount() < cellsBefore);

        System.out.println("Células livres depois: "
                + getAvailableCellsCount());
    }

    /**
     * Tenta efetuar um único disparo sobre a primeira
     * célula por tentar.
     *
     * Devolve {@code false} (em vez de lançar exceção)
     * quando o DOM re-renderizou entre passos, para que
     * o {@link WebDriverWait} repita a operação.
     *
     * @return true se o clique foi disparado
     */
    private boolean tryFireOnce() {
        try {
            WebElement cell = driver.findElements(untriedCells)
                    .stream()
                    .filter(WebElement::isDisplayed)
                    .findFirst()
                    .orElse(null);

            if (cell == null) {
                return false;
            }

            System.out.println("Célula selecionada: "
                    + cell.getAttribute("class"));

            Actions actions = new Actions(driver);
            actions.moveToElement(cell).perform();

            WebElement target = cell
                    .findElements(By.cssSelector(".target"))
                    .stream()
                    .filter(WebElement::isDisplayed)
                    .findFirst()
                    .orElse(cell);

            System.out.println("Alvo encontrado: "
                    + target.getAttribute("class"));

            try {
                actions.moveToElement(target).click().perform();
            } catch (Exception e) {
                ((JavascriptExecutor) driver)
                        .executeScript("arguments[0].click();", target);
            }

            System.out.println("Disparo executado.");
            return true;

        } catch (StaleElementReferenceException
                 | org.openqa.selenium.ElementClickInterceptedException e) {
            return false;
        }
    }

    /**
     * Efetua disparos até encontrar um presente
     * ou atingir o limite máximo de tentativas.
     *
     * @param maxShots número máximo de disparos
     * @return true se encontrar um presente
     */
    public boolean searchForGift(int maxShots) {

        for (int i = 0; i < maxShots; i++) {

            waitForPlayerTurn();

            if (isGiftPresent()) {
                return true;
            }

            if (getAvailableCellsCount() == 0) {
                return false;
            }

            fireAtAvailableCell();
        }

        waitForPlayerTurn();

        return isGiftPresent();
    }

    /**
     * Aguarda até que a quantidade de munições
     * especiais aumente.
     *
     * @param previousAmmunition quantidade de munições
     *                           antes de recolher o presente
     */
    public void waitForAmmunitionIncrease(int previousAmmunition) {
        wait.until(d ->
                getTotalAmmunition() > previousAmmunition);
    }
}