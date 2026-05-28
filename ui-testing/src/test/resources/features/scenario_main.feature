  # language: ru
  @ui @login
  Функция: Авторизация на the-internet.herokuapp.com
  Как пользователь сайта,
  Я хочу проверить форму входа,
  Чтобы убедиться в её корректной работе.

  Предыстория:
  Допустим открыта страница логина

  @smoke @positive
  Сценарий: Успешный вход с корректными данными
  Когда я ввожу логин "tomsmith" и пароль "SuperSecretPassword!"
  И нажимаю кнопку "Login"
  Тогда я вижу сообщение содержащее "You logged into a secure area!"

  @negative
  Структура сценария: Неуспешный вход
  Когда я ввожу логин "<login>" и пароль "<password>"
  И нажимаю кнопку "Login"
  Тогда я вижу сообщение содержащее "<message>"

  Примеры:
  | login    | password   | message                   |
  | wrong    | wrong      | Your username is invalid! |
  | tomsmith | wrong-pass | Your password is invalid! |