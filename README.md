# Appium tests (Android, UiAutomator2, JUnit 5)

Готовый каркас проекта под ДЗ 2.4: два теста (пустая строка, открытие новой Activity).

## Требования
- JDK 17+
- Android SDK + `adb`
- Node.js LTS, Appium 2 (`npm i -g appium @appium/doctor`) и драйвер `uiautomator2` (`appium driver install uiautomator2`)

## Настройка локаторов
Отредактируйте `src/test/resources/appium/locators.properties` (минимум заполните `expectedDefault.text` и при желании `*.id`). 
Если `*.id` не указаны, тесты попытаются искать элементы по текстам кнопок из `*.text`.

## Запуск
1. Запустите сервер Appium: `appium`
2. Подключите устройство/эмулятор: `adb devices`
3. Запуск из консоли:
```bash
# Путь к APK (если хотите ставить APK при старте)
./gradlew test -Dapp.path="/absolute/path/to/sample-debug.apk"

# Или запуск установленного приложения через appPackage/appActivity
./gradlew test -Dapp.package="com.example" -Dapp.activity="com.example.ui.MainActivity"
```
4. В IntelliJ IDEA добавьте VM options у конфигурации теста:
```
-Dapp.path="C:\\path\\to\\sample-debug.apk"
```

## Частые проблемы
- Несколько устройств → добавьте `-Dudid=<serial>`
- Неверные локаторы → проверьте через Appium Inspector и обновите `locators.properties`
# HW_Appium
