package iscteiul.ista.blackbattleship.tests.selenide_125309.pages;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Condition.*;

public class BattleBoardPage {

    public void waitForBoard() {
        // O Selenide espera automaticamente até 4s, mas podemos forçar uma espera maior
        $("td.cell-0-0").shouldBe(visible, java.time.Duration.ofSeconds(15));
    }

    public void fireAtCoordinate(int row, int col) {
        String selector = "td.cell-" + row + "-" + col;
        $(selector).shouldBe(clickable).click();
        // O Selenide já espera que o clique aconteça, só damos um pequeno intervalo para a animação
        try { Thread.sleep(500); } catch (Exception e) {}
    }

    public boolean isCellAttacked(int row, int col) {
        String selector = "td.cell-" + row + "-" + col;
        String classes = $(selector).getAttribute("class");
        return classes != null && !classes.contains("null");
    }

    public boolean isPaperManVisible() {
        // Verifica se o cabeçalho do jogo está visível
        return $x("//*[contains(text(), 'Paper Man')]").isDisplayed();
    }
}