package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.HomePage;
import iscteiul.ista.blackbattleship.pages.GamePage;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import static org.junit.jupiter.api.Assertions.*;

public class US08_HistoryTest {
    private WebDriver driver;

    @BeforeEach
    void setUp() {
        WebDriverManager.firefoxdriver().setup();
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.get("https://papergames.io/en/battleship");
    }

    @Test
    @DisplayName("US08 - O histórico regista o disparo no tabuleiro")
    void deveVerificarHistoricoDeJogadas() {
        HomePage home = new HomePage(driver);
        home.handleCookies();

        // 1. Entrar no lobby e meter o nome
        home.clickPlayVsRobot();
        home.enterNickname("TestBot_History");

        // Pausa para o jogo carregar o lobby principal
        try { Thread.sleep(2000); } catch (Exception e) {}

        // 2. Caso vá para o lobby, volta a clicar para entrar na partida
        try { home.clickPlayVsRobot(); } catch (Exception e) {}

        // 3. A GamePage trata de esperar pelo tabuleiro
        GamePage game = new GamePage(driver);
        game.isBoardVisible();

        // 4. Disparo no canto para registar no histórico
        int linha = 9;
        int coluna = 9;

        System.out.println("A disparar para " + linha + "," + coluna + "...");
        game.fireAtCoordinate(linha, coluna);

        // 5. A célula deve ficar atacada (hit ou miss)
        assertTrue(game.isCellAttacked(linha, coluna),
                "O histórico devia registar o disparo (a célula devia mudar de estado).");

        System.out.println("US08 Passou: O histórico registou a jogada.");
    }

    @AfterEach
    void tearDown() {
        if (driver != null) driver.quit();
    }
}