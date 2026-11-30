package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.HomePage;
import iscteiul.ista.blackbattleship.pages.GamePage;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import static org.junit.jupiter.api.Assertions.*;

public class US05_FeedbackTest {
    private WebDriver driver;

    @BeforeEach
    void setUp() {
        WebDriverManager.firefoxdriver().setup();
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.get("https://papergames.io/en/battleship");
    }

    @Test
    @DisplayName("US05 - Feedback visual de fogo/água ao disparar")
    void deveMostrarFeedbackDeTiro() {
        HomePage home = new HomePage(driver);
        home.handleCookies();

        // 1. Entrar no jogo
        home.clickPlayVsRobot();
        home.enterNickname("TestBot_Feedback");

        // Pausa para o lobby estabilizar
        try { Thread.sleep(2000); } catch (Exception e) {}

        try {
            home.clickPlayVsRobot(); // Clica novamente caso vá para o lobby principal
        } catch (Exception e) {}

        GamePage game = new GamePage(driver);
        game.isBoardVisible();

        // 2. Disparar IMEDIATAMENTE numa célula (ex: 0,0) para não dar tempo ao robot
        int linha = 0;
        int coluna = 0;

        System.out.println("A disparar para " + linha + "," + coluna + "...");
        game.fireAtCoordinate(linha, coluna);

        // 3. Verificar se o feedback visual apareceu (a célula deixou de ser 'null')
        boolean disparoRegistado = game.isCellAttacked(linha, coluna);

        // 4. Validação: O disparo foi registado (seja fogo ou água, a classe mudou)
        assertTrue(disparoRegistado,
                "US05 Falhou: O feedback visual não apareceu. A célula não mudou de estado.");

        System.out.println("US05 Passou: O feedback visual foi detetado na célula.");
    }

    @AfterEach
    void tearDown() {
        if (driver != null) driver.quit();
    }
}