package ru.netology.appium;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Waits {
    public static WebElement untilVisible(org.openqa.selenium.WebDriver driver, By by, long seconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(seconds))
                .until(ExpectedConditions.visibilityOfElementLocated(by));
    }

    public static WebElement untilPresent(org.openqa.selenium.WebDriver driver, By by, long seconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(seconds))
                .until(d -> d.findElement(by));
    }

    public static By byTextEquals(String text) {
        // экранируем двойные кавычки внутри текста
        String safe = text.replace("\"", "\\\"");
        String ui = String.format("new UiSelector().text(\"%s\")", safe);
        return AppiumBy.androidUIAutomator(ui);
    }

    public static By byTextContains(String text) {
        String safe = text.replace("\"", "\\\"");
        String ui = String.format("new UiSelector().textContains(\"%s\")", safe);
        return AppiumBy.androidUIAutomator(ui);
    }

}
