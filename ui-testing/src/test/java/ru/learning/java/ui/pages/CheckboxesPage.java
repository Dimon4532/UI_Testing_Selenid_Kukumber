package ru.learning.java.ui.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.checked;
import static com.codeborne.selenide.Condition.not;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object для страницы <a href="https://the-internet.herokuapp.com/checkboxes">...</a>
 */
public class CheckboxesPage {

  private static final String PATH = "/checkboxes";

  private final SelenideElement title = $("h3");
  private final ElementsCollection checkboxes = $$("#checkboxes input[type='checkbox']");

  public CheckboxesPage openPage() {
    open(PATH);
    title.shouldBe(visible);
    return this;
  }

  /** Возвращает чекбокс по индексу (1-based — как привычнее людям). */
  public SelenideElement checkbox(int oneBasedIndex) {
    return checkboxes.get(oneBasedIndex - 1);
  }

  public CheckboxesPage check(int oneBasedIndex) {
    SelenideElement cb = checkbox(oneBasedIndex);
    if (!cb.isSelected()) {
      cb.click();
    }
    cb.shouldBe(checked);
    return this;
  }

  public CheckboxesPage uncheck(int oneBasedIndex) {
    SelenideElement cb = checkbox(oneBasedIndex);
    if (cb.isSelected()) {
      cb.click();
    }
    cb.shouldBe(not(checked));
    return this;
  }
}