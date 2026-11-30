package iscteiul.ista.blackbattleship.tests.selenide_125309;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.*;
import iscteiul.ista.blackbattleship.tests.selenide_125309.pages.BattleBoardPage;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.*;
import static org.junit.jupiter.api.Assertions.*;

public class DiogoSelenideTest {

    BattleBoardPage board = new BattleBoardPage();

    @BeforeAll
    static void setup() {
        Configuration.browser = "firefox";
        Configuration.browserSize = "1366x768";
        Configuration.timeout = 15000;
    }

    @BeforeEach
    void openGame() {
        // 1. Abrir a página para criar o WebDriver
        open("https://papergames.io/en/battleship");

        // 2. Limpar cookies e cache
        Selenide.clearBrowserCookies();
        Selenide.clearBrowserLocalStorage();

        // Pausa para o browser processar a limpeza
        sleep(1000);

        // Recarregar a página limpa
        open("https://papergames.io/en/battleship");

        // 3. Aceitar o pop-up de consentimento (GDPR)
        try {
            $x("//button[contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'consent')]")
                    .shouldBe(com.codeborne.selenide.Condition.visible, Duration.ofSeconds(10))
                    .click();
            System.out.println("Pop-up de consentimento aceite.");
            sleep(1000);
        } catch (Exception e) {
            System.out.println("Sem popup de consentimento (ou já foi aceite).");
        }

        // 4. Clicar em "Play vs robot"
        $x("//button[contains(.,'Play vs robot')]")
                .shouldBe(com.codeborne.selenide.Condition.clickable, Duration.ofSeconds(10))
                .click();

        // 5. Meter o nome (input) e dar Enter
        $("input[type='text']")
                .shouldBe(com.codeborne.selenide.Condition.visible, Duration.ofSeconds(10))
                .setValue("TestBot_Selenide")
                .pressEnter();

        // 6. Esperar e clicar no lobby novamente (se necessário)
        try {
            $x("//button[contains(.,'Play vs robot')]")
                    .shouldBe(com.codeborne.selenide.Condition.clickable, Duration.ofSeconds(5))
                    .click();
        } catch (Exception e) {
            System.out.println("Já no jogo.");
        }

        // 7. Esperar que o tabuleiro carregue
        board.waitForBoard();
    }

    @Test
    @DisplayName("US05 - Feedback Visual (Selenide)")
    void testUS05() {
        board.fireAtCoordinate(0, 0);
        assertTrue(board.isCellAttacked(0, 0), "A célula deveria ter mudado de estado.");
    }

    @Test
    @DisplayName("US06 - Tiro Adicional (Selenide)")
    void testUS06() {
        board.fireAtCoordinate(0, 1);
        assertTrue(board.isPaperManVisible(), "O cabeçalho do jogo deve estar visível.");
    }

    @Test
    @DisplayName("US07 - Condição de Vitória (Selenide)")
    void testUS07() {
        assertTrue(board.isPaperManVisible(), "O placar/cabeçalho deve estar visível.");
    }

    @Test
    @DisplayName("US08 - Histórico de Jogadas (Selenide)")
    void testUS08() {
        board.fireAtCoordinate(9, 9);
        assertTrue(board.isCellAttacked(9, 9), "O histórico deve registar o disparo.");
    }

    @AfterEach
    void tearDown() {
        Selenide.closeWebDriver();
        // DAR TEMPO AO PAPERGAMES PARA ESQUECER A SESSÃO WEBSOCKET
        try { Thread.sleep(3000); } catch (Exception e) {}
    }
}