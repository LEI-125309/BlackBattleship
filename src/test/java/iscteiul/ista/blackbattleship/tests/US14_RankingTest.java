package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.US14_RankingPage;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Page Test Class para a User Story 14 (Ranking).
 */
public class US14_RankingTest {
    private WebDriver driver;
    private US14_RankingPage page;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://papergames.io/en/battleship");
        page = new US14_RankingPage(driver);
    }

    @Test
    public void testViewRanking() throws InterruptedException {
        Thread.sleep(2000);
        page.acceptCookies();
        Thread.sleep(1000);

        page.scrollToRanking();
        Thread.sleep(1000);

        assertTrue(page.isVisible(), "A secção de Ranking (RANKA) deveria estar visível.");
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}