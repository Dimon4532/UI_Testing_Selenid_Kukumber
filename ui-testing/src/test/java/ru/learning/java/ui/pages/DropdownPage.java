package ru.learning.java.ui.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.selected;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object для страницы <a href="https://the-internet.herokuapp.com/dropdown">...</a>
 */
public class DropdownPage {

  private static final String PATH = "/dropdown";

  private final SelenideElement title = $("h3");
  private final SelenideElement dropdown = $("#dropdown");

  @Step("Открываем страницу Dropdown")
  public DropdownPage openPage() {
    open(PATH);
    title.shouldBe(visible);
    dropdown.shouldBe(visible);
    return this;
  }

  @Step("Выбираем опцию по тексту: {0}")
  public DropdownPage selectByVisibleText(String optionText) {
    dropdown.shouldBe(visible).selectOption(optionText);
    return this;
  }

  @Step("Получаем выбранную опцию")
  public SelenideElement selectedOption() {
    return dropdown.shouldBe(visible).getSelectedOption();
  }

  @Step("Проверяем выбранную опцию: {0}")
  public DropdownPage shouldHaveSelectedOption(String expectedText) {
    selectedOption().shouldBe(selected).shouldHave(exactText(expectedText));
    return this;
  }
}
