package iscteiul.ista.blackbattleship.pages.selenide_124579;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

/**
 * Page Object Class para a User Story 14 usando Selenide.
 */
public class US14_SelenidePage {

    private final SelenideElement rankingSection = $(".area-ranka");

    @Step("Aceitar os cookies de consentimento")
    public void acceptCookies() {
        try {
            $(".fc-cta-consent").shouldBe(visible, Duration.ofSeconds(5)).click();
            $(".fc-dialog-overlay").shouldNotBe(visible, Duration.ofSeconds(5));
        } catch (Exception e) {
            // Se o banner não aparecer, avança
        }
    }

    @Step("Fazer scroll até à secção de Ranking (RANKA)")
    public void scrollToRanking() {
        rankingSection.scrollTo().shouldBe(visible);
    }
}