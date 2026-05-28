package ru.learning.java.ui;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import ru.learning.java.ui.config.SelenideConfig;

import static com.codeborne.selenide.Selenide.closeWebDriver;

/**
 * Базовый класс для UI-тестов на Selenide.
 * Вся конфигурация Selenide вынесена в {@link SelenideConfig}.
 */
public abstract class BaseUiTest {

  @BeforeAll
  static void configureSelenide() {
    SelenideConfig.setUp();
  }

  @AfterEach
  void closeBrowserAfterTest() {
    closeWebDriver();
  }

  @AfterAll
  static void cleanup() {
    SelenideConfig.tearDown();
  }
}