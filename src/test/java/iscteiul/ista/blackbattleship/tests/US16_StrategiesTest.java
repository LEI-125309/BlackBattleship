package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.US16_StrategiesPage;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Page Test Class para a User Story 16.
 * Contém os testes JUnit que validam o acesso à secção de estratégias.
 */
public class US16_StrategiesTest {
    private WebDriver driver;
    private US16_StrategiesPage page;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://papergames.io/en/battleship");
        page = new US16_StrategiesPage(driver);
    }

    @Test
    public void testViewStrategies() throws InterruptedException {
        Thread.sleep(2000);
        page.acceptCookies();
        Thread.sleep(1000);

        page.scrollToStrategies();
        Thread.sleep(1000);

        assertTrue(page.isVisible(), "A secção de Estratégias deveria estar visível.");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}