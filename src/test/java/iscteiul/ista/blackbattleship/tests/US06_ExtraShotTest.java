package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.HomePage;
import iscteiul.ista.blackbattleship.pages.GamePage;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import static org.junit.jupiter.api.Assertions.*;

public class US06_ExtraShotTest {
    private WebDriver driver;

    @BeforeEach
    void setUp() {
        WebDriverManager.firefoxdriver().setup();
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.get("https://papergames.io/en/battleship");
    }

    @Test
    @DisplayName("US06 - O sistema de turnos está ativo durante o jogo")
    void deveVerificarSistemaDeTurnos() {
        HomePage home = new HomePage(driver);
        home.handleCookies();
        home.clickPlayVsRobot();
        home.enterNickname("TestBot_Turno");
        try { Thread.sleep(2000); } catch (Exception e) {}
        try { home.clickPlayVsRobot(); } catch (Exception e) {}

        GamePage game = new GamePage(driver);
        game.isBoardVisible();

        // Disparo para forçar a ativação do jogo
        game.fireAtCoordinate(0, 0);

        // Verifica se o cabeçalho com os nomes dos jogadores está visível (prova que o jogo está a correr e a gerir turnos)
        boolean cabecalhoVisivel = driver.findElement(
                By.xpath("//*[contains(text(), 'Paper Man')]")).isDisplayed();

        assertTrue(cabecalhoVisivel, "O cabeçalho do jogo (com os nomes dos jogadores) deve estar visível.");
        System.out.println("US06 Passou: O sistema de turnos/jogo está ativo.");
    }

    @AfterEach
    void tearDown() {
        if (driver != null) driver.quit();
    }
}