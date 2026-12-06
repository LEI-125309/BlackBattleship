package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.UserStory10;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Teste de aceitação da User Story 10:
 * utilização do Míssil Grande e validação
 * da sua área de impacto em cruz.
 *
 * @author Diego Costa - 127523
 */
public class UserStory10Test {

    private WebDriver driver;
    private UserStory10 page;

    private static final int MAX_ATTEMPTS = 10;

    /**
     * Configura o navegador e inicia uma partida.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();

        driver.manage().window().maximize();

        page = new UserStory10(driver);

        page.startGame("Diego127523");
    }

    /**
     * Valida o impacto do Míssil Grande em cinco
     * células e o consumo de uma munição.
     */
    @Test
    public void testLargeMissile() {

        // Obter munições do Míssil Grande.
        assertTrue(page.obtainMissile(MAX_ATTEMPTS),
                "Não foi possível obter o Míssil Grande.");

        // Guardar a quantidade inicial de munições.
        int ammunitionBefore = page.getMissileAmmunition();

        assertTrue(ammunitionBefore > 0,
                "O Míssil Grande deve possuir munições.");

        System.out.println("Munições antes: " + ammunitionBefore);

        // Encontrar uma cruz com cinco células livres.
        int[] coordinates = page.findAvailableCross();

        int row = coordinates[0];
        int col = coordinates[1];

        System.out.println("Centro do disparo: "
                + row + "-" + col);

        // Validar o estado inicial das cinco células.
        int cellsBefore = page.countAvailableCrossCells(row, col);

        assertEquals(5, cellsBefore,
                "As cinco células devem estar livres.");

        System.out.println("Células livres antes: " + cellsBefore);

        // Selecionar e disparar o Míssil Grande.
        page.selectMissile();
        page.fireMissile(row, col);

        // Aguardar pela atualização do jogo.
        page.waitForCrossImpact(row, col);
        page.waitForMissileConsumption(ammunitionBefore);

        // Obter o estado final das células.
        int cellsAfter = page.countAvailableCrossCells(row, col);

        System.out.println("Células livres depois: " + cellsAfter);

        // Validar o impacto nas cinco células.
        assertEquals(0, cellsAfter,
                "As cinco células da cruz devem ser atingidas.");

        // Obter a quantidade final de munições.
        int ammunitionAfter = page.getMissileAmmunition();

        System.out.println("Munições depois: " + ammunitionAfter);

        // Validar o consumo de uma munição.
        assertEquals(ammunitionBefore - 1, ammunitionAfter,
                "O Míssil Grande deve consumir uma munição.");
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
