package ru.netology.appium;

import io.appium.java_client.AppiumBy;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SampleAppTests extends BaseTest {

    private By editTextLocator() {
        String id = Config.get("editText.id");
        if (!id.isBlank()) return AppiumBy.id(id);

        // Fallback: первый EditText на экране
        return AppiumBy.className("android.widget.EditText");
    }

    private By changeBtnLocator() {
        String id = Config.get("changeBtn.id");
        if (!id.isBlank()) return AppiumBy.id(id);

        String txt = Config.get("changeBtn.text");
        if (!txt.isBlank()) return Waits.byTextContains(txt);

        // Последний шанс: кнопка по классу (может быть несколько)
        return AppiumBy.className("android.widget.Button");
    }

    private By openActivityBtnLocator() {
        String id = Config.get("openActivityBtn.id");
        if (!id.isBlank()) return AppiumBy.id(id);

        String txt = Config.get("openActivityBtn.text");
        if (!txt.isBlank()) return Waits.byTextContains(txt);

        return AppiumBy.className("android.widget.Button");
    }

    private WebElement findResultLabelOnNewActivity(String expectedText) {
        String id = Config.get("resultText.id");
        if (!id.isBlank()) {
            return Waits.untilVisible(driver, AppiumBy.id(id), 10);
        }
        // Fallback: ищем элемент, у которого текст == ожидаемому
        return Waits.untilVisible(driver, Waits.byTextEquals(expectedText), 10);
    }

    private WebElement findMainLabelOnCurrentActivity() {
        String id = Config.get("textView.id");
        if (!id.isBlank()) return Waits.untilVisible(driver, AppiumBy.id(id), 5);

        String expectedDefault = Config.get("expectedDefault.text");
        if (!expectedDefault.isBlank()) {
            return Waits.untilVisible(driver, Waits.byTextEquals(expectedDefault), 5);
        }

        throw new IllegalStateException("Не удалось определить главный TextView. " +
                "Укажите textView.id или expectedDefault.text в locators.properties");
    }

    @Test
    @DisplayName("Пустая строка (и пробелы) не меняют ранее установленный текст")
    void emptyStringIsRejected() {
        // 1) Ставим заведомо НЕ дефолтное значение и применяем
        String seed = "KeepMe";
        WebElement input = Waits.untilVisible(driver, editTextLocator(), 5);
        input.clear();
        input.sendKeys(seed);

        WebElement changeBtn = Waits.untilVisible(driver, changeBtnLocator(), 5);
        changeBtn.click();

        // 2) Фиксируем фактическое текущее значение после успешной установки
        String current = findMainLabelOnCurrentActivity().getText();
        // если в приложении есть префиксы типа "You entered: ...", можешь заменить на assertTrue(contains)
        assertEquals(seed, current, "Базовое значение должно установиться перед проверкой пустого ввода");

        // 3) Пытаемся установить пустую строку
        input = Waits.untilVisible(driver, editTextLocator(), 5);
        input.clear();
        input.sendKeys("");              // пусто
        changeBtn.click();

        String afterEmpty = findMainLabelOnCurrentActivity().getText();
        assertEquals(current, afterEmpty, "Пустая строка не должна менять ранее установленный текст");

        // 4) (доп.) Пытаемся установить строку из пробелов
        input = Waits.untilVisible(driver, editTextLocator(), 5);
        input.clear();
        input.sendKeys("   ");           // только пробелы
        changeBtn.click();

        String afterSpaces = findMainLabelOnCurrentActivity().getText();
        assertEquals(current, afterSpaces, "Строка из пробелов не должна менять ранее установленный текст");
    }
    @Test @DisplayName("Открытие новой Activity и передача текста")
    void openNewActivityWithText() {
        String sample = Config.get("sample.text");
        if (sample.isBlank()) sample = "Netology";
        WebElement input = Waits.untilVisible(driver, editTextLocator(), 5);
        input.clear();
        input.sendKeys(sample);
        WebElement btn = Waits.untilVisible(driver, openActivityBtnLocator(), 5);
        btn.click();
        WebElement result = findResultLabelOnNewActivity(sample);
        assertEquals(sample, result.getText(), "Текст должен отобразиться в новой Activity"); }
}
