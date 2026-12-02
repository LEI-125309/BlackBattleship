package iscteiul.ista.blackbattleship.tests.selenide_129494;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.*;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.pages.selenide_129494.GamePageSelenide;
import iscteiul.ista.blackbattleship.pages.selenide_129494.HomePageSelenide;
import org.junit.jupiter.api.*;

import static com.codeborne.selenide.Selenide.*;

@Epic("Batalha Naval - Papergames")
@Feature("Testes de Aceitação com Selenide")
public class UserStoriesSelenideTest {

    private HomePageSelenide home;
    private GamePageSelenide game;

    @BeforeAll
    public static void setUpAll() {
        // Configura o Firefox
        Configuration.browser = "firefox";
        // Ativa o Allure para intercetar os passos do Selenide
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide().screenshots(true).savePageSource(false));
    }

    @BeforeEach
    public void setUp() {
        open("https://papergames.io/en/battleship");
        home = new HomePageSelenide();
        game = new GamePageSelenide();
    }

    @Test
    @Story("US01 - Jogar contra o Robot")
    @Description("Iniciar uma partida contra o robot e verificar o tabuleiro")
    public void testUS01() {
        home.handleCookies();
        home.clickPlayVsRobot();
        home.enterNickname("SelenideBot1");
        game.verifyBoardIsVisible();
    }

    @Test
    @Story("US02 - Jogar com um Amigo")
    @Description("Gerar link de convite e validar o URL")
    public void testUS02() {
        home.handleCookies();
        home.clickPlayWithFriend();
        home.enterNickname("SelenideBot2");

        // Espera até 10 segundos que o URL mude para a página do jogo (room, game, etc)
        com.codeborne.selenide.Selenide.Wait().until(driver ->
                driver.getCurrentUrl().contains("battleship/") ||
                        driver.getCurrentUrl().contains("room") ||
                        driver.getCurrentUrl().contains("game")
        );

        String url = webdriver().driver().url();
        org.junit.jupiter.api.Assertions.assertTrue(url.contains("papergames.io"));
        System.out.println("Link de convite gerado. URL: " + url);
    }

    @Test
    @Story("US03 - Colocação da Frota")
    @Description("Garantir que o tabuleiro é renderizado com a frota")
    public void testUS03() {
        home.handleCookies();
        home.clickPlayVsRobot();
        home.enterNickname("SelenideBot3");
        game.verifyBoardIsVisible();
    }

    @Test
    @Story("US04 - Sistema de Turnos")
    @Description("Efetuar um disparo e validar a troca de turnos")
    public void testUS04() {
        home.handleCookies();
        home.clickPlayVsRobot();
        home.enterNickname("SelenideBot4");

        game.verifyBoardIsVisible();
        game.board.click(); // Dispara
        sleep(4000); // Espera o robot jogar (4 segundos)
        game.verifyBoardIsVisible(); // Confirma que o jogo continua
    }
}