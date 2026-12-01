package iscteiul.ista.blackbattleship.tests.selenide_124579;

import com.codeborne.selenide.Configuration;
import io.qameta.allure.*;
import iscteiul.ista.blackbattleship.pages.selenide_124579.US16_SelenidePage;
import org.junit.jupiter.api.*;

import static com.codeborne.selenide.Selenide.open;

@Epic("Batalha Naval - BlackBattleship")
@Feature("Mecânicas de Jogo")
public class US16_SelenideTest {

    private US16_SelenidePage page;

    @BeforeEach
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.timeout = 10000;
        open("https://papergames.io/en/battleship");
        page = new US16_SelenidePage();
    }

    @Test
    @Story("US16 - Página de Estratégias")
    @Description("Testa o scroll até à secção de estratégias e dicas.")
    @Severity(SeverityLevel.NORMAL)
    public void testViewStrategies() {
        page.acceptCookies();
        page.scrollToStrategies();
    }
}