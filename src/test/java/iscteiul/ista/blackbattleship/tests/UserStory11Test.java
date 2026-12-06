
package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.UserStory11;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Teste de aceitação da User Story 11:
 * utilização da Chuva de Mísseis e validação
 * dos impactos em múltiplas células.
 *
 * @author Diego Costa - 127523
 */
public class UserStory11Test {

    private WebDriver driver;
    private UserStory11 page;

    private static final int MAX_ATTEMPTS = 10;

    /**
     * Configura o navegador e inicia uma partida.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();

        driver.manage().window().maximize();

        page = new UserStory11(driver);

        page.startGame("Diego127523");
    }

    /**
     * Valida o impacto da Chuva de Mísseis em múltiplas
     * células e o consumo de uma munição.
     */
    @Test
    public void testMissileRain() {

        // Obter munições da Chuva de Mísseis.
        assertTrue(page.obtainMissile(MAX_ATTEMPTS),
                "Não foi possível obter a Chuva de Mísseis.");

        // Guardar a quantidade inicial de munições.
        int ammunitionBefore = page.getMissileAmmunition();

        assertTrue(ammunitionBefore > 0,
                "A Chuva de Mísseis deve possuir munições.");

        System.out.println("Munições antes: " + ammunitionBefore);

        // Guardar a quantidade inicial de células livres.
        int cellsBefore = page.getAvailableCellsCount();

        assertTrue(cellsBefore > 1,
                "Devem existir múltiplas células livres.");

        System.out.println("Células livres antes: " + cellsBefore);

        // Selecionar e disparar a Chuva de Mísseis.
        page.selectMissile();
        page.fireMissile();

        // Aguardar pela atualização do jogo.
        page.waitForMissileImpact(cellsBefore);
        page.waitForMissileConsumption(ammunitionBefore);

        // Obter a quantidade final de células livres.
        int cellsAfter = page.getAvailableCellsCount();

        System.out.println("Células livres depois: " + cellsAfter);

        // Calcular a quantidade de células afetadas.
        int affectedCells = cellsBefore - cellsAfter;

        System.out.println("Células afetadas: " + affectedCells);

        // Validar o impacto em múltiplas células.
        assertTrue(affectedCells > 1,
                "A Chuva de Mísseis deve atingir múltiplas células.");

        // Obter a quantidade final de munições.
        int ammunitionAfter = page.getMissileAmmunition();

        System.out.println("Munições depois: " + ammunitionAfter);

        // Validar o consumo de uma munição.
        assertEquals(ammunitionBefore - 1, ammunitionAfter,
                "A Chuva de Mísseis deve consumir uma munição.");
    }

    /**
     * Encerra o navegador após cada teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
