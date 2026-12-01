package iscteiul.ista.blackbattleship.tests.selenide_124579;

import com.codeborne.selenide.Configuration;
import io.qameta.allure.*;
import iscteiul.ista.blackbattleship.pages.selenide_124579.US15_SelenidePage;
import org.junit.jupiter.api.*;

import static com.codeborne.selenide.Selenide.open;

@Epic("Batalha Naval - BlackBattleship")
@Feature("Mecânicas de Jogo")
public class US15_SelenideTest {

    private US15_SelenidePage page;

    @BeforeEach
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.timeout = 10000;
        open("https://papergames.io/en/battleship");
        page = new US15_SelenidePage();
    }

    @Test
    @Story("US15 - Página de Regras")
    @Description("Testa o scroll até à secção de regras do jogo.")
    @Severity(SeverityLevel.NORMAL)
    public void testViewRules() {
        page.acceptCookies();
        page.scrollToRules();
    }
}