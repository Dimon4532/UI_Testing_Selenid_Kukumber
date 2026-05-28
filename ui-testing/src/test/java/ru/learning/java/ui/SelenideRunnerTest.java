package ru.learning.java.ui;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Step;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.learning.java.ui.pages.CheckboxesPage;
import ru.learning.java.ui.pages.LoginPage;

import static com.codeborne.selenide.Condition.checked;
import static com.codeborne.selenide.Condition.not;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.title;
import static com.codeborne.selenide.WebDriverRunner.url;
import static org.assertj.core.api.Assertions.assertThat;

/**
 * UI-тесты на Selenide.
 */
@Epic("Selenide UI Demo")
@Feature("the-internet.herokuapp.com")
@DisplayName("Selenide: демонстрационные UI-тесты")
public class SelenideRunnerTest extends BaseUiTest {

  private final LoginPage loginPage = new LoginPage();
  private final CheckboxesPage checkboxesPage = new CheckboxesPage();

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

  @Test
  @Story("Navigation")
  @DisplayName("4. Открытие главной страницы и переход по ссылке")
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