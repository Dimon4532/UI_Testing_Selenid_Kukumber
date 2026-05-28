package ru.learning.java.ui.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object для страницы https://the-internet.herokuapp.com/login
 */
public class LoginPage {

  private static final String PATH = "/login";

  private final SelenideElement usernameInput = $("#username");
  private final SelenideElement passwordInput = $("#password");
  private final SelenideElement loginButton   = $("button[type='submit']");
  private final SelenideElement flashMessage  = $("#flash");

  /** Открывает страницу логина */
  public LoginPage openPage() {
    open(PATH);
    return this;
  }

  public LoginPage typeUsername(String username) {
    usernameInput.shouldBe(visible).setValue(username);
    return this;
  }

  public LoginPage typePassword(String password) {
    passwordInput.shouldBe(visible).setValue(password);
    return this;
  }

  public LoginPage submit() {
    loginButton.click();
    return this;
  }

  public LoginPage shouldShowMessageContaining(String expected) {
    flashMessage.shouldBe(visible).shouldHave(text(expected));
    return this;
  }
}