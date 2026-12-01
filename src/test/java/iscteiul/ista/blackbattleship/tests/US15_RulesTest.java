package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.US15_RulesPage;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Page Test Class para a User Story 15.
 * Contém os testes JUnit que validam o acesso à secção de regras.
 */
public class US15_RulesTest {
    private WebDriver driver;
    private US15_RulesPage page;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://papergames.io/en/battleship");
        page = new US15_RulesPage(driver);
    }

    @Test
    public void testViewRules() throws InterruptedException {
        Thread.sleep(2000);
        page.acceptCookies();
        Thread.sleep(1000);

        page.scrollToRules();
        Thread.sleep(1000);

        assertTrue(page.isVisible(), "A secção de Regras deveria estar visível.");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}