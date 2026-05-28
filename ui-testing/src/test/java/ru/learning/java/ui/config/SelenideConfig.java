package ru.learning.java.ui.config;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;

import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Единая точка конфигурации Selenide для всех видов UI-тестов:
 * JUnit-тестов ({@code BaseUiTest}) и Cucumber-сценариев ({@code UiHooks}).
 */
public final class SelenideConfig {

  public static final String ALLURE_LISTENER_NAME = "AllureSelenide";

  private static final AtomicBoolean CONFIGURED = new AtomicBoolean(false);

  private SelenideConfig() {}

  /**
   * Применяет настройки Selenide один раз за JVM-процесс.
   * Повторные вызовы безопасны и игнорируются.
   */
  public static void setUp() {
    if (!CONFIGURED.compareAndSet(false, true)) {
      return;
    }

    Configuration.browser = System.getProperty("selenide.browser", "chrome");
    Configuration.browserSize = System.getProperty("selenide.browserSize", "1920x1080");
    Configuration.headless = Boolean.parseBoolean(
      System.getProperty("selenide.headless", "false")
    );
    Configuration.timeout = Long.parseLong(
      System.getProperty("selenide.timeout", "6000")
    );
    Configuration.pageLoadTimeout = Long.parseLong(
      System.getProperty("selenide.pageLoadTimeout", "30000")
    );
    Configuration.baseUrl = System.getProperty(
      "selenide.baseUrl",
      "https://the-internet.herokuapp.com"
    );

    SelenideLogger.addListener(
      ALLURE_LISTENER_NAME,
      new AllureSelenide()
        .screenshots(true)
        .savePageSource(false)
    );
  }

  /** Снимает Allure-listener (после прогона тестов). */
  public static void tearDown() {
    SelenideLogger.removeListener(ALLURE_LISTENER_NAME);
    CONFIGURED.set(false);
  }
}