package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.US15_RulesPage;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.*;

public class US15_RulesTest {
    private WebDriver driver;
    private US15_RulesPage page;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://papergames.io/en/battleship");
        page = new US15_RulesPage(driver);
    }

    @Test
    public void testAccessRules() throws InterruptedException {
        // Faz scroll até às regras
        page.scrollToRules();
        Thread.sleep(2000);

        // Verifica se o texto não está vazio
        assertFalse(page.getRulesText().isEmpty(), "O texto das regras deveria estar visível.");
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}