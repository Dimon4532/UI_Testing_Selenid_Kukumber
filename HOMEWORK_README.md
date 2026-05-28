# Практическое задание: расширяем UI-тесты на Selenide + Cucumber

## 🎯 Цель

Закрепить на практике паттерны, которые уже использованы в учебном проекте:

- Page Object на Selenide;
- step-definitions и `.feature`-файлы на Cucumber (русский Gherkin);
- Allure-репорты (`@Step`, `@Story`, скриншоты на падении);
- единая точка конфигурации Selenide (`SelenideConfig`).

Все задания выполняются на глобальной заглушке **https://the-internet.herokuapp.com**.

## 📋 Что нужно сделать

Выполнить **все 4 задания**:

> ⚠️ Каждое задание должно сопровождаться:
> - хотя бы одним **JUnit-тестом** в `SelenideRunnerTest` (или новом классе-наследнике `BaseUiTest`),
> - хотя бы одним **Cucumber-сценарием** в `.feature`-файле,
> - аннотациями Allure (`@Epic`, `@Feature`, `@Story`, `@Step`),
> - **Page Object**-классом в пакете `ru.learning.java.ui.pages`.

---

## Задание 1. Dropdown List

Страница: `/dropdown`

Реализовать сценарий выбора опции в выпадающем списке и проверки, что выбранное значение действительно стало активным.

### Задачи:
- Создать `DropdownPage` с методами `openPage()`, `selectByVisibleText(String)`, `selectedOption()`.
- Написать JUnit-тест и Cucumber-сценарий «выбор опции по тексту».
- В тестах проверить, что после выбора в `<select>` отображается ожидаемая опция.
- Добавить параметризацию: проверьте выбор всех доступных опций через JUnit `@ParameterizedTest` **и** через Cucumber `Scenario Outline` с `Examples`.
- Добавить проверку, что нельзя выбрать опцию, которой нет в списке (бросается исключение или элемент не появляется как `selected`).
- Использовать `Selenide`-условия (например, `Condition.selectedText`) вместо ручных сравнений строк.

---

## Задание 2. Checkboxes + DataTable

Страница: `/checkboxes` (уже частично покрыта `CheckboxesPage` — расширьте её).

Цель — научиться передавать в Cucumber-шаг **таблицу состояний** через `DataTable`.

### Задачи
- Добавить в `CheckboxesPage` метод, возвращающий `Map<Integer, Boolean>` — текущее состояние всех чекбоксов.
- Создать Cucumber-шаг вида:
  ```gherkin
  Тогда чекбоксы находятся в состоянии:
    | номер | состояние |
    | 1     | checked   |
    | 2     | unchecked |
  ```
- Реализовать step-definition с использованием `DataTable` или `List<Map<String, String>>`.
- Реализовать также шаг вида «привести чекбоксы в состояние:» (тоже с `DataTable`) — он должен **установить** все указанные чекбоксы в нужное состояние.
- Покрыть сценарием 2 кейса: «всё отмечено» и «всё снято», используя `Background` для общих шагов.
- Добавить JUnit-тест с `@DisplayName` и `@Description`, проверяющий идемпотентность: повторное проставление того же состояния не меняет UI.

---

## Задание 3. Dynamic Loading

Страница: `/dynamic_loading/2`

На этой странице по клику на «Start» элемент появляется через несколько секунд. Цель — отработать **явные ожидания Selenide** (`shouldBe(visible)`, `shouldHave(text(...))`) и понимание разницы между `Configuration.timeout` и одноразовым ожиданием.

### Задачи
- Создать `DynamicLoadingPage` с методами `openPage()`, `startLoading()`, `loadedText()`.
- Написать JUnit-тест, который кликает «Start» и дожидается появления текста `Hello World!`.
- Написать соответствующий Cucumber-сценарий.
- Сделать кастомный одноразовый таймаут для ожидания (например, 10 секунд) — **не меняя** глобальный `Configuration.timeout`. Изучите API Selenide на этот счёт.
- Добавить сценарий с **негативной проверкой**: до клика по «Start» элемент `Hello World!` отсутствует (используйте подходящее условие Selenide).
- Прикрепить к Allure-отчёту HTML-страницу `page source` в момент успешной загрузки как attachment.

---

## Задание 4. Параметризация запуска и профили

Цель — научиться менять поведение тестов без изменения кода: через системные свойства и Maven-профили.

### Задачи
- Не меняя `SelenideConfig`, запустить тесты:
    - в headless-режиме: `mvn test -Dselenide.headless=true`,
    - с другим размером окна: `-Dselenide.browserSize=1366x768`.
- В отчёте Allure (или хотя бы в README репозитория) приложить скриншот / описание того, как менялось поведение.
- Добавить в `pom.xml` два Maven-профиля: `local` (по умолчанию) и `ci`.
    - В `ci` тесты должны запускаться headless и с увеличенным `selenide.timeout`.
    - В `local` — с открытым окном браузера.
- В README репозитория опишисать команды запуска для каждого профиля.
- Реализовать Cucumber-теги (`@smoke`, `@regression`) и научиться запускать только smoke-сценарии через системное свойство `cucumber.filter.tags`.

---

## 📚 Полезные ссылки

- [Selenide — официальная документация](https://selenide.org/documentation.html)
- [Selenide JavaDoc — `Condition`](https://selenide.org/javadoc/current/com/codeborne/selenide/Condition.html)
- [Selenide JavaDoc — `Configuration`](https://selenide.org/javadoc/current/com/codeborne/selenide/Configuration.html)
- [Cucumber — Gherkin Reference](https://cucumber.io/docs/gherkin/reference/)
- [Cucumber — Data Tables](https://github.com/cucumber/cucumber-jvm/tree/main/datatable)
- [Allure — JUnit 5 Adapter](https://allurereport.org/docs/junit5/)
- [the-internet.herokuapp.com — список страниц-полигонов](https://the-internet.herokuapp.com/)

Удачи! 🚀