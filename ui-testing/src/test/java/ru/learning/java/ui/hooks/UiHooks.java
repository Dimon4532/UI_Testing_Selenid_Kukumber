package ru.learning.java.ui.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import ru.learning.java.ui.config.SelenideConfig;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.screenshot;
import static com.codeborne.selenide.Selenide.webdriver;

/**
 * Глобальные хуки Cucumber + Selenide.
 * Конфигурация Selenide вынесена в {@link SelenideConfig}.
 */
public class UiHooks {

  @Before(order = 0)
  public void setUpSelenide() {
    SelenideConfig.setUp();
  }

  @After(order = 1)
  public void attachOnFailure(Scenario scenario) {
    if (scenario.isFailed()) {
      screenshot("failure-" + scenario.getName().replaceAll("\\s+", "_"));
      Allure.addAttachment("Final URL", webdriver().driver().url());
    }
  }

  @After(order = 0)
  public void tearDown() {
    closeWebDriver();
  }
}