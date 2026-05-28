package ru.learning.java.ui.steps;

import io.cucumber.java.ru.Допустим;
import io.cucumber.java.ru.И;
import io.cucumber.java.ru.Когда;
import io.cucumber.java.ru.Тогда;
import io.qameta.allure.Step;
import ru.learning.java.ui.pages.LoginPage;

public class LoginSteps {

  private final LoginPage loginPage = new LoginPage();

  @Допустим("открыта страница логина")
  @Step("Открываем страницу логина")
  public void openLoginPage() {
    loginPage.openPage();
  }

  @Когда("я ввожу логин {string} и пароль {string}")
  @Step("Вводим креды: {0} / {1}")
  public void enterCredentials(String username, String password) {
    loginPage.typeUsername(username).typePassword(password);
  }

  @И("нажимаю кнопку {string}")
  @Step("Нажимаем кнопку {0}")
  public void clickButton(String buttonName) {
    loginPage.submit();
  }

  @Тогда("я вижу сообщение содержащее {string}")
  @Step("Проверяем сообщение: {0}")
  public void verifyFlashMessage(String expected) {
    loginPage.shouldShowMessageContaining(expected);
  }
}