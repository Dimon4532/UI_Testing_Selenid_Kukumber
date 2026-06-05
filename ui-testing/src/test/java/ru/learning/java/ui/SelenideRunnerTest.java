package ru.learning.java.ui;

import com.codeborne.selenide.ex.ElementNotFound;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Step;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import ru.learning.java.ui.pages.CheckboxesPage;
import ru.learning.java.ui.pages.DropdownPage;
import ru.learning.java.ui.pages.LoginPage;

import static com.codeborne.selenide.Condition.checked;
import static com.codeborne.selenide.Condition.not;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.title;
import static com.codeborne.selenide.WebDriverRunner.url;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * UI-тесты на Selenide.
 */
@Epic("Selenide UI Demo")
@Feature("the-internet.herokuapp.com")
@DisplayName("Selenide: демонстрационные UI-тесты")
public class SelenideRunnerTest extends BaseUiTest {

  private final LoginPage loginPage = new LoginPage();
  private final CheckboxesPage checkboxesPage = new CheckboxesPage();
  private final DropdownPage dropdownPage = new DropdownPage();

  @Test
  @Story("Login Form")
  @DisplayName("1. Успешный логин: открывает окно, заполняет поля, кликает Login")
  @Description("Простой happy-path: видно, как Selenide заполняет поля и нажимает кнопку.")
  void successfulLoginShowsSecureArea() {
    loginPage.openPage()
             .typeUsername("tomsmith")
             .typePassword("SuperSecretPassword!")
             .submit()
             .shouldShowMessageContaining("You logged into a secure area!");

    // Дополнительная проверка — что нас перенаправило на /secure
    assertThat(url()).endsWith("/secure");
  }

  @Test
  @Story("Login Form")
  @DisplayName("2. Неверный пароль показывает ошибку")
  void invalidPasswordShowsError() {
    loginPage.openPage()
             .typeUsername("tomsmith")
             .typePassword("wrong-pass")
             .submit()
             .shouldShowMessageContaining("Your password is invalid!");
  }

  @Test
  @Story("Checkboxes")
  @DisplayName("3. Управление чекбоксами: проставить и снять")
  void checkboxesCanBeToggled() {
    checkboxesPage.openPage()
                  .check(1)      // первый отмечаем
                  .uncheck(2);   // второй снимаем

    checkboxesPage.checkbox(1).shouldBe(checked);
    checkboxesPage.checkbox(2).shouldBe(not(checked));
  }

  @ParameterizedTest(name = "Опция: {0}")
  @ValueSource(strings = {"Option 1", "Option 2"})
  @Story("Dropdown")
  @DisplayName("4. Выбор опции в выпадающем списке по тексту")
  @Description("Проверяем все доступные для выбора опции dropdown по видимому тексту.")
  void dropdownOptionCanBeSelectedByVisibleText(String optionText) {
    dropdownPage.openPage()
                .selectByVisibleText(optionText)
                .shouldHaveSelectedOption(optionText);
  }

  @Test
  @Story("Dropdown")
  @DisplayName("5. Нельзя выбрать опцию, которой нет в dropdown")
  void missingDropdownOptionCannotBeSelected() {
    dropdownPage.openPage();

    assertThatThrownBy(() -> dropdownPage.selectByVisibleText("Option 3"))
      .isInstanceOf(ElementNotFound.class)
      .hasMessageContaining("Option 3");
  }

  @Test
  @Story("Navigation")
  @DisplayName("6. Открытие главной страницы и переход по ссылке")
  void canNavigateFromHome() {
    openHome();
    // На главной есть ссылка "Form Authentication"
    $("a[href='/login']").shouldBe(visible).click();

    $("h2").shouldHave(text("Login Page"));
    assertThat(title()).contains("The Internet");
  }

  // ── Allure step как обычный метод ────────────────────────────────────────
  @Step("Открываем главную страницу the-internet.herokuapp.com")
  private void openHome() {
    com.codeborne.selenide.Selenide.open("/");
    $("h1.heading").shouldHave(text("Welcome to the-internet"));
  }
}
