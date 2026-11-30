package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.HomePage;
import iscteiul.ista.blackbattleship.pages.GamePage;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import static org.junit.jupiter.api.Assertions.*;

public class US07_VictoryTest {
    private WebDriver driver;

    @BeforeEach
    void setUp() {
        WebDriverManager.firefoxdriver().setup();
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.get("https://papergames.io/en/battleship");
    }

    @Test
    @DisplayName("US07 - O marcador de vitória está presente no jogo")
    void deveVerificarMarcadorDeVitoria() {
        HomePage home = new HomePage(driver);
        home.handleCookies();
        home.clickPlayVsRobot();
        home.enterNickname("TestBot_Win");
        try { Thread.sleep(2000); } catch (Exception e) {}
        try { home.clickPlayVsRobot(); } catch (Exception e) {}

        GamePage game = new GamePage(driver);
        game.isBoardVisible();

        // Verifica se o placar no topo (que mostra o progresso do jogador e do robô) está visível
        boolean placarVisivel = driver.findElement(
                By.xpath("//*[contains(text(), 'Paper Man')]")).isDisplayed();

        assertTrue(placarVisivel, "O placar de vitória/score deve estar visível.");
        System.out.println("US07 Passou: O marcador de vitória está presente.");
    }

    @AfterEach
    void tearDown() {
        if (driver != null) driver.quit();
    }
}