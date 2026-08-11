package ru.praktikum.scooter.util;

import ru.praktikum.scooter.model.Courier;
import ru.praktikum.scooter.model.CourierCredentials;
import ru.praktikum.scooter.model.Order;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class TestData {

    public static Courier randomCourier() {

        String randomValue = UUID.randomUUID()
                .toString()
                .substring(0, 8);

        return new Courier(
                "courier_" + randomValue,
                "password123",
                "Max"
        );
    }

    public static CourierCredentials credentialsWithWrongPassword(Courier courier) {
        return new CourierCredentials(
                courier.getLogin(),
                "wrongPassword"
        );
    }

    public static CourierCredentials nonexistentCourierCredentials() {
        return new CourierCredentials(
                "nonexistent_" + UUID.randomUUID(),
                "password123"
        );
    }

    public static Order orderWithColors(List<String> colors) {

        return new Order(
                "Max",
                "Test",
                "Moscow, Test street 1",
                4,
                "+7 800 355 35 35",
                5,
                LocalDate.now().plusDays(2).toString(),
                "Test order",
                colors
        );
    }
}