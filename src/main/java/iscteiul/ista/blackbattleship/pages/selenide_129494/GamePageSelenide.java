package iscteiul.ista.blackbattleship.pages.selenide_129494;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Condition.*;

public class GamePageSelenide {
    public SelenideElement board = $("canvas, [class*='board'], [id*='board']");

    public void verifyBoardIsVisible() {
        board.shouldBe(visible);
    }
}