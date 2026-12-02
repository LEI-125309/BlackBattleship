package iscteiul.ista.blackbattleship.pages.selenide_129494;

import com.codeborne.selenide.SelenideElement;
import java.time.Duration;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Condition.*;

public class HomePageSelenide {
    public SelenideElement cookieBtn = $x("//button[normalize-space()='Consent' or normalize-space()='Accept all' or normalize-space()='Do not consent']");

    public SelenideElement robotBtn = $x("//button[contains(.,'Play vs robot') or contains(.,'robot')]");
    public SelenideElement friendBtn = $x("//button[contains(.,'Play with a friend') or contains(.,'friend')]");

    // usar um seletor mais abrangente para garantir que apanhamos a caixa de texto
    public SelenideElement nicknameInput = $("input[type='text'], input[placeholder*='ame'], input[placeholder*='ickname']");

    public void handleCookies() {
        try {
            cookieBtn.shouldBe(visible, Duration.ofSeconds(3)).click();
            System.out.println("Cookies aceites/recusados.");
        } catch (Throwable e) {
            System.out.println("Popup de cookies não apareceu, a continuar...");
        }
    }

    public void clickPlayVsRobot() {
        robotBtn.shouldBe(clickable, Duration.ofSeconds(10)).click();
    }

    public void clickPlayWithFriend() {
        friendBtn.shouldBe(clickable, Duration.ofSeconds(10)).click();
    }

    public void enterNickname(String nickname) {
        try {
            // Espera no máximo 3 segundos pela caixa de texto.
            // Se aparecer, preenche e dá Enter.
            nicknameInput.shouldBe(visible, Duration.ofSeconds(3)).setValue(nickname);
            nicknameInput.pressEnter();
            System.out.println("Nickname preenchido: " + nickname);
        } catch (Throwable e) {
            // Se a caixa não aparecer, é porque o site já se lembra de nós.
            System.out.println("Caixa de nickname nao apareceu (site ja memorizou o utilizador). A continuar...");
        }
    }
}