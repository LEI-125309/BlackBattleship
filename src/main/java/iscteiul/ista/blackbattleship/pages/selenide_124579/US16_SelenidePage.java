package iscteiul.ista.blackbattleship.pages.selenide_124579;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

/**
 * Page Object Class para a User Story 16 usando Selenide.
 */
public class US16_SelenidePage {

    private final SelenideElement strategiesSection = $x("//h2[contains(text(), 'Battleships strategy')]");

    @Step("Aceitar os cookies de consentimento")
    public void acceptCookies() {
        try {
            $(".fc-cta-consent").shouldBe(visible, Duration.ofSeconds(5)).click();
            $(".fc-dialog-overlay").shouldNotBe(visible, Duration.ofSeconds(5));
        } catch (Exception e) {}
    }

    @Step("Fazer scroll até à secção de Estratégias")
    public void scrollToStrategies() {
        strategiesSection.scrollTo().shouldBe(visible);
    }
}