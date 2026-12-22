package ru.netology.data;

import com.github.javafaker.Faker;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class DataGenerator {

    private DataGenerator() {}

    private static final Faker faker = new Faker(new Locale("ru"));

    public static String generateCity() {
        String[] cities = {"Москва", "Казань", "Томск", "Новосибирск", "Екатеринбург"};
        return cities[faker.random().nextInt(cities.length)];
    }

    public static String generateName() {
        return faker.name().fullName();
    }

    public static String generatePhone() {
        return "+7" + faker.number().digits(10);
    }

    public static String generateDate(int daysFromNow) {
        return LocalDate.now().plusDays(daysFromNow)
                .format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));
    }
}