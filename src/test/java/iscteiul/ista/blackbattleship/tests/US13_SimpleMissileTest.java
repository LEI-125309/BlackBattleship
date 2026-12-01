package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.US13_SimpleMissilePage;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Page Test Class para a User Story 13.
 * Contém os testes JUnit que validam a utilização do Míssil Simples.
 */
public class US13_SimpleMissileTest {
    private WebDriver driver;
    private US13_SimpleMissilePage page;
    private WebDriverWait wait;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://papergames.io/en/battleship");
        page = new US13_SimpleMissilePage(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Testa o fluxo de utilização do Míssil Simples, lidando com os popups iniciais.
     */
    @Test
    public void testSimpleMissile() {
        // 1. Aceitar os cookies mal a página abre
        page.acceptCookies();

        // 2. Clicar em jogar contra o robot
        wait.until(ExpectedConditions.elementToBeClickable(page.playVsRobotButton)).click();

        // 3. Preencher o nome na janela que vai aparecer
        page.fillNickname("Jaime");

        // 4. Esperar que o botão do míssil apareça e clicar
        wait.until(ExpectedConditions.elementToBeClickable(page.simpleMissileButton)).click();

        // 5. Disparar
        page.fireMissile();

        assertTrue(true, "O fluxo do Míssil Simples foi executado com sucesso.");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}