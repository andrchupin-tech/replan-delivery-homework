package ru.netology;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Keys;
import ru.netology.data.DataGenerator;
import ru.netology.data.UserInfo;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class OrderReplanTest {

    @BeforeEach
    void setUp() {
        Configuration.browser = "chrome";
        Configuration.headless = Boolean.parseBoolean(System.getProperty("selenide.headless", "false"));
        Configuration.timeout = 15000;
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
        $("[data-test-id='date'] input").clear();
        $("[data-test-id='date'] input").setValue(firstDate);
        $("[data-test-id='date'] input").press(Keys.ENTER);
        $("[data-test-id='name'] input").setValue(user.getName());
        $("[data-test-id='phone'] input").setValue(user.getPhone());
        $(".checkbox__box").click();
        $("button.button_view_extra").click();
        $("[data-test-id='success-notification']").shouldBe(visible, Duration.ofSeconds(20));

        // Повторная заявка с новой датой
        open("http://localhost:9999");
        $("[data-test-id='city'] input").setValue(user.getCity());
        $("[data-test-id='date'] input").clear();
        $("[data-test-id='date'] input").setValue(secondDate);
        $("[data-test-id='date'] input").press(Keys.ENTER);
        $("[data-test-id='name'] input").setValue(user.getName());
        $("[data-test-id='phone'] input").setValue(user.getPhone());
        $(".checkbox__box").click();
        $("button.button_view_extra").click();

        // Появляется предложение перепланировать
        $("[data-test-id='replan-notification']").shouldBe(visible, Duration.ofSeconds(20));
        $("[data-test-id='replan-notification'] button").click();

        // Успешное перепланирование
        $("[data-test-id='success-notification']").shouldBe(visible, Duration.ofSeconds(20));
    }
}