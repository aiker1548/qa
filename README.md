# UI-автотесты: сайт Books to Scrape и Android-приложение Wikipedia

Java 11+, Maven, Selenium 4, Appium Java Client, TestNG, WebDriverManager.

## Структура
- `src/test/java/pages/web`, `pages/mobile` — Page Object
- `src/test/java/tests/web`, `tests/mobile` — тесты
- `src/test/java/utils` — чтение настроек
- `src/test/resources/config.properties` — настройки (переопределяются через `-Dключ=значение`)

## Веб-тесты (https://books.toscrape.com)
Нужны JDK 11+, Maven 3.8+, Google Chrome.

    mvn test
    mvn test -Dweb.headless=true

Сценарии: элементы главной; переход по категориям (DataProvider, 3 набора); пагинация; карточка книги; возврат по хлебным крошкам.

## Мобильные тесты (Wikipedia)
1. Установить Android Studio, задать `ANDROID_HOME`, создать и запустить эмулятор (рекомендуется Pixel, API 34). Язык системы — English.
2. Установить Node.js, затем Appium и драйвер:

       npm install -g appium
       appium driver install uiautomator2

3. Скачать APK Wikipedia с https://releases.wikimedia.org/mobile/android/wikipedia/ и установить:

       adb install wikipedia.apk

4. В отдельном терминале запустить `appium`.
5. Проверить имя устройства (`adb devices`) и запустить:

       mvn test -Dsuite=testng-mobile.xml
       mvn test -Dsuite=testng-mobile.xml -Ddevice.name=emulator-5556

Сценарии: поиск статьи (2 набора); проверка заголовка; прокрутка до раздела.

## Отчёты
После запуска: `target/surefire-reports/index.html`.


