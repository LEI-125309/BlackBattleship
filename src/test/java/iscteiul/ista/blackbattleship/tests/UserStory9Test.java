package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.UserStory9;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste de aceitação da User Story 09:
 * aparecimento e recolha de presentes durante
 * uma partida de Batalha Naval.
 *
 * @author Diego Costa - 127523
 */
public class UserStory9Test {

    private WebDriver driver;
    private UserStory9 page;

    private static final int MAX_SHOTS = 50;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory9(driver);
        page.startGame("Diego127523");
    }

    @Test
    public void testGiftAppearanceAndCollection() {

        boolean giftFound = page.searchForGift(MAX_SHOTS);

        assertTrue(giftFound,
                "Nenhum presente encontrado após "
                        + MAX_SHOTS + " disparos.");

        assertTrue(page.isGiftPresent(),
                "O presente deve estar visível no tabuleiro.");

        int ammunitionBefore = page.getTotalAmmunition();
        System.out.println("Munições antes: " + ammunitionBefore);

        page.collectGift();
        page.waitForAmmunitionIncrease(ammunitionBefore);

        int ammunitionAfter = page.getTotalAmmunition();
        System.out.println("Munições depois: " + ammunitionAfter);

        assertTrue(ammunitionAfter > ammunitionBefore,
                "A recolha do presente deve aumentar as munições.");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}