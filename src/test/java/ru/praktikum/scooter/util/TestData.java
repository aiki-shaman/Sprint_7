package ru.praktikum.scooter.util;

import ru.praktikum.scooter.model.Courier;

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
}