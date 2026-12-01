package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.US14_RankingPage;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.*;

public class US14_RankingTest {
    private WebDriver driver;
    private US14_RankingPage page;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://papergames.io/en/battleship");
        page = new US14_RankingPage(driver);
    }

    @Test
    public void testConsultRanking() throws InterruptedException {
        // Faz scroll até à secção de ranking
        page.scrollToRanking();
        Thread.sleep(2000); // Pausa para visualizares o scroll

        assertTrue(page.isRankingVisible(), "A secção do ranking deveria estar visível após o scroll.");
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}