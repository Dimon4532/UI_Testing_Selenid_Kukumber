package ru.learning.java.ui.steps;

import com.codeborne.selenide.ex.ElementNotFound;
import io.cucumber.java.ru.Допустим;
import io.cucumber.java.ru.Когда;
import io.cucumber.java.ru.Тогда;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Step;
import io.qameta.allure.Story;
import ru.learning.java.ui.pages.DropdownPage;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

@Epic("Selenide UI Demo")
@Feature("Dropdown")
public class DropdownSteps {

  private final DropdownPage dropdownPage = new DropdownPage();

  @Допустим("открыта страница выпадающего списка")
  @Story("Выбор опции по тексту")
  @Step("Открываем страницу выпадающего списка")
  public void openDropdownPage() {
    dropdownPage.openPage();
  }

  @Когда("я выбираю опцию {string} по тексту")
  @Story("Выбор опции по тексту")
  @Step("Выбираем опцию по тексту: {0}")
  public void selectOptionByText(String optionText) {
    dropdownPage.selectByVisibleText(optionText);
  }

  @Тогда("в выпадающем списке активна опция {string}")
  @Story("Выбор опции по тексту")
  @Step("Проверяем активную опцию: {0}")
  public void verifySelectedOption(String expectedText) {
    dropdownPage.shouldHaveSelectedOption(expectedText);
  }

  @Тогда("нельзя выбрать опцию {string}, которой нет в списке")
  @Story("Отсутствующая опция")
  @Step("Проверяем, что отсутствующую опцию нельзя выбрать: {0}")
  public void missingOptionCannotBeSelected(String optionText) {
    assertThatThrownBy(() -> dropdownPage.selectByVisibleText(optionText))
      .isInstanceOf(ElementNotFound.class)
      .hasMessageContaining(optionText);
  }
}
