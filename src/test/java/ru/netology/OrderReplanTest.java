package ru.netology;

import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Keys;
import ru.netology.data.DataGenerator;
import ru.netology.data.UserInfo;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class OrderReplanTest {

    @BeforeAll
    public static void setupAll() {
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide()
                .screenshots(true)
                .savePageSource(true));
    }

    @BeforeEach
    void setUp() {
        open("http://localhost:9999");
    }

    @Test
    void shouldReplanMeeting() {
        UserInfo user = new UserInfo(
                DataGenerator.generateCity(),
                DataGenerator.generateName(),
                DataGenerator.generatePhone()
        );
        String firstDate = DataGenerator.generateDate(4);
        String secondDate = DataGenerator.generateDate(7);

        // Первая заявка
        $("[data-test-id='city'] input").setValue(user.getCity());
        $("[data-test-id='city'] input").press(Keys.TAB);
        $("[data-test-id='date'] input").click();
        $("[data-test-id='date'] input").press(Keys.chord(Keys.CONTROL, "a"));
        $("[data-test-id='date'] input").press(Keys.BACK_SPACE);
        $("[data-test-id='date'] input").setValue(firstDate);
        $("[data-test-id='name'] input").setValue(user.getName());
        $("[data-test-id='phone'] input").setValue(user.getPhone());
        $(".checkbox__box").click();
        $("button.button_view_extra").click();
        $("[data-test-id='success-notification']")
                .shouldBe(visible, Duration.ofSeconds(20))
                .shouldHave(text("Встреча успешно запланирована на " + firstDate));

        // Повторная заявка с новой датой
        open("http://localhost:9999");
        $("[data-test-id='city'] input").setValue(user.getCity());
        $("[data-test-id='city'] input").press(Keys.TAB);
        $("[data-test-id='date'] input").click();
        $("[data-test-id='date'] input").press(Keys.chord(Keys.CONTROL, "a"));
        $("[data-test-id='date'] input").press(Keys.BACK_SPACE);
        $("[data-test-id='date'] input").setValue(secondDate);
        $("[data-test-id='name'] input").setValue(user.getName());
        $("[data-test-id='phone'] input").setValue(user.getPhone());
        $(".checkbox__box").click();
        $("button.button_view_extra").click();

        // Появляется предложение перепланировать
        $("[data-test-id='replan-notification']")
                .shouldBe(visible, Duration.ofSeconds(20))
                .shouldHave(text("У вас уже запланирована встреча на другую дату. Перепланировать?"));
        $("[data-test-id='replan-notification'] button").click();

        // Успешное перепланирование
        $("[data-test-id='success-notification']")
                .shouldBe(visible, Duration.ofSeconds(20))
                .shouldHave(text("Встреча успешно запланирована на " + secondDate));
    }
}