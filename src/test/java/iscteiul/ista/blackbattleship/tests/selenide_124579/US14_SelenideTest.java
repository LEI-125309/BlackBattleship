package iscteiul.ista.blackbattleship.tests.selenide_124579;

import com.codeborne.selenide.Configuration;
import io.qameta.allure.*;
import iscteiul.ista.blackbattleship.pages.selenide_124579.US14_SelenidePage;
import org.junit.jupiter.api.*;

import static com.codeborne.selenide.Selenide.open;

@Epic("Batalha Naval - BlackBattleship")
@Feature("Mecânicas de Jogo")
public class US14_SelenideTest {

    private US14_SelenidePage page;

    @BeforeEach
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.timeout = 10000;
        open("https://papergames.io/en/battleship");
        page = new US14_SelenidePage();
    }

    @Test
    @Story("US14 - Consultar Ranking Geral")
    @Description("Testa o scroll até à secção de ranking (RANKA).")
    @Severity(SeverityLevel.NORMAL)
    public void testViewRanking() {
        page.acceptCookies();
        page.scrollToRanking();
    }
}