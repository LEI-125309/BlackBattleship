package iscteiul.ista.blackbattleship.tests.selenide_124579;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import io.qameta.allure.*;
import iscteiul.ista.blackbattleship.pages.selenide_124579.US13_SelenidePage;
import org.junit.jupiter.api.*;

import static com.codeborne.selenide.Selenide.open;

@Epic("Batalha Naval - BlackBattleship")
@Feature("Mecânicas de Jogo")
public class US13_SelenideTest {

    private US13_SelenidePage page;

    @BeforeEach
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.timeout = 10000; // Espera automática de 10s
        open("https://papergames.io/en/battleship");
        page = new US13_SelenidePage();
    }

    @Test
    @Story("US13 - Arma Base: Míssil Simples")
    @Description("Testa a utilização do míssil simples e o disparo no tabuleiro.")
    @Severity(SeverityLevel.CRITICAL)
    public void testSimpleMissile() {
        page.acceptCookies();
        page.clickPlayVsRobot();
        page.fillNickname("Jaime");
        page.selectSimpleMissile();
        page.fireMissile();
    }
}