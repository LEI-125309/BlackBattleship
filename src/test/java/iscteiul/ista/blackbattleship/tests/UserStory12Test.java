
package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.UserStory12;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Teste de aceitação da User Story 12:
 * utilização do Míssil Nuclear e validação
 * da sua área de impacto de 13 células.
 *
 * @author Diego Costa - 127523
 */
public class UserStory12Test {

    private WebDriver driver;
    private UserStory12 page;

    private static final int MAX_ATTEMPTS = 10;

    /**
     * Configura o navegador e inicia uma partida.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();

        driver.manage().window().maximize();

        page = new UserStory12(driver);

        page.startGame("Diego127523");
    }

    /**
     * Valida o impacto do Míssil Nuclear em 13
     * células e o consumo de uma munição.
     */
    @Test
    public void testNuclearMissile() {

        // Obter munições do Míssil Nuclear.
        assertTrue(page.obtainMissile(MAX_ATTEMPTS),
                "Não foi possível obter o Míssil Nuclear.");

        // Guardar a quantidade inicial de munições.
        int ammunitionBefore = page.getMissileAmmunition();

        assertTrue(ammunitionBefore > 0,
                "O Míssil Nuclear deve possuir munições.");

        System.out.println("Munições antes: " + ammunitionBefore);

        // Encontrar uma área com 13 células livres.
        int[] coordinates = page.findAvailableNuclearArea();

        int row = coordinates[0];
        int col = coordinates[1];

        System.out.println("Centro do disparo: "
                + row + "-" + col);

        // Validar o estado inicial da área de impacto.
        int cellsBefore =
                page.countAvailableNuclearCells(row, col);

        assertEquals(13, cellsBefore,
                "As 13 células devem estar livres.");

        System.out.println("Células livres antes: " + cellsBefore);

        // Selecionar e disparar o Míssil Nuclear.
        page.selectMissile();
        page.fireMissile(row, col);

        // Aguardar pela atualização do jogo.
        page.waitForNuclearImpact(row, col);
        page.waitForMissileConsumption(ammunitionBefore);

        // Obter o estado final da área de impacto.
        int cellsAfter =
                page.countAvailableNuclearCells(row, col);

        System.out.println("Células livres depois: " + cellsAfter);

        // Validar o impacto nas 13 células.
        assertEquals(0, cellsAfter,
                "As 13 células da área nuclear devem ser atingidas.");

        // Calcular a quantidade de células afetadas.
        int affectedCells = cellsBefore - cellsAfter;

        System.out.println("Células afetadas: " + affectedCells);

        assertEquals(13, affectedCells,
                "O Míssil Nuclear deve atingir as 13 células esperadas.");

        // Obter a quantidade final de munições.
        int ammunitionAfter = page.getMissileAmmunition();

        System.out.println("Munições depois: " + ammunitionAfter);

        // Validar o consumo de uma munição.
        assertEquals(ammunitionBefore - 1, ammunitionAfter,
                "O Míssil Nuclear deve consumir uma munição.");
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
