package iscteiul.ista.blackbattleship.pages.selenide_124579;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;

/**
 * Page Object Class para a User Story 13 usando Selenide.
 */
public class US13_SelenidePage {

    private final SelenideElement playVsRobotBtn = $(".w-100:nth-child(2) > .btn .flex-grow-1");
    private final SelenideElement nicknameInput = $("input[placeholder='Nickname']");
    private final SelenideElement continueBtn = $(byText("Continue"));
    private final SelenideElement missileBtn = $("button:has(img[alt='missile'])");
    private final SelenideElement boardCell = $("td[class*='cell-']");

    @Step("Aceitar os cookies de consentimento")
    public void acceptCookies() {
        try {
            // Espera até 5 segundos para o botão aparecer e clica
            $(".fc-cta-consent").shouldBe(visible, Duration.ofSeconds(5)).click();
            // Espera que o fundo escuro da janela de cookies desapareça
            $(".fc-dialog-overlay").shouldNotBe(visible, Duration.ofSeconds(5));
        } catch (Exception e) {
            // Se o banner não aparecer, ele simplesmente avança
        }
    }

    @Step("Clicar no botão Jogar vs Robot")
    public void clickPlayVsRobot() {
        playVsRobotBtn.click();
    }

    @Step("Inserir o nickname: {0}")
    public void fillNickname(String nickname) {
        nicknameInput.shouldBe(visible).setValue(nickname);
        continueBtn.click();
    }

    @Step("Selecionar a arma Míssil Simples")
    public void selectSimpleMissile() {
        // Usa ClickOptions.usingJavaScript() para garantir que o clique não é intercetado
        missileBtn.shouldBe(clickable).click(ClickOptions.usingJavaScript());
    }

    @Step("Disparar no tabuleiro")
    public void fireMissile() {
        boardCell.shouldBe(visible).click(ClickOptions.usingJavaScript());
    }
}