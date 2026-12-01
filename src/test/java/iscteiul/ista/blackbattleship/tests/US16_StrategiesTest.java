package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.US16_StrategiesPage;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.*;

public class US16_StrategiesTest {
    private WebDriver driver;
    private US16_StrategiesPage page;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://papergames.io/en/battleship");
        page = new US16_StrategiesPage(driver);
    }

    @Test
    public void testAccessStrategies() throws InterruptedException {
        // Faz scroll até às estratégias
        page.scrollToStrategies();
        Thread.sleep(2000);

        assertTrue(page.isStrategiesVisible(), "A secção de estratégias deveria estar visível.");
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}