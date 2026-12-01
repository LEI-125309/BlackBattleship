package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Page Object Class para a User Story 13 (Míssil Simples).
 * Contém os localizadores e métodos para interagir com o tabuleiro e armas.
 */
public class US13_SimpleMissilePage {

    // Localizador para o botão de jogar contra o robot
    @FindBy(css = ".w-100:nth-child(2) > .btn .flex-grow-1")
    public WebElement playVsRobotButton;

    // Localizador para o botão do Míssil Simples
    @FindBy(xpath = "//img[@alt='missile']")
    public WebElement simpleMissileButton;

    // Localizador para a célula do tabuleiro
    @FindBy(css = ".target")
    public WebElement targetCell;

    // Localizador para o botão de confirmar que quer sair do jogo (btn-danger)
    @FindBy(css = ".btn-danger")
    public WebElement leaveGameButton;

    public US13_SimpleMissilePage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    /** Clica no botão para iniciar um jogo contra o robot. */
    public void clickPlayVsRobot() {
        playVsRobotButton.click();
    }

    /** Seleciona a arma "Míssil Simples". */
    public void selectSimpleMissile() {
        simpleMissileButton.click();
    }

    /** Dispara a arma selecionada para uma célula do tabuleiro. */
    public void fireMissile() {
        targetCell.click();
    }

    /** Sai do jogo atual. */
    public void leaveGame() {
        leaveGameButton.click();
    }
}