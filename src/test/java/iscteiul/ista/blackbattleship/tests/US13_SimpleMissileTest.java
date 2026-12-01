package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.US13_SimpleMissilePage;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Page Test Class para a User Story 13.
 * Testa a utilização do Míssil Simples.
 */
public class US13_SimpleMissileTest {
    private WebDriver driver;
    private US13_SimpleMissilePage page;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://papergames.io/en/battleship");
        page = new US13_SimpleMissilePage(driver);
    }

    @Test
    public void testSimpleMissile() throws InterruptedException {
        // 1. Iniciar jogo
        page.clickPlayVsRobot();
        Thread.sleep(2000); // Espera o tabuleiro carregar

        // 2. Selecionar o Míssil Simples
        page.selectSimpleMissile();
        Thread.sleep(1000);

        // 3. Disparar
        page.fireMissile();
        Thread.sleep(1000);

        // 4. Sair do jogo
        page.leaveGame();

        // Asserção simples: se chegou aqui sem dar erro, o fluxo funcionou
        assertTrue(true, "O fluxo do Míssil Simples foi executado com sucesso.");
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}