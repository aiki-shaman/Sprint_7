package ru.praktikum.scooter.tests;

import io.qameta.allure.Feature;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import ru.praktikum.scooter.client.CourierClient;
import ru.praktikum.scooter.model.Courier;
import ru.praktikum.scooter.util.TestData;

import static org.hamcrest.Matchers.equalTo;

@Feature("Courier creation")
public class CourierCreateTest extends BaseApiTest {

    private final CourierClient courierClient = new CourierClient();

    private Courier courier;

    @AfterEach
    public void cleanUp() {
        courierClient.safeDelete(courier);
    }

    @Test
    @DisplayName("Courier can be created")
    public void courierCanBeCreated() {

        courier = TestData.randomCourier();

        courierClient.create(courier)
                .then()
                .statusCode(201)
                .body("ok", equalTo(true));
    }

    @Test
    @DisplayName("Two identical couriers cannot be created")
    public void cannotCreateTwoIdenticalCouriers() {

        courier = TestData.randomCourier();

        courierClient.create(courier)
                .then()
                .statusCode(201);

        courierClient.create(courier)
                .then()
                .statusCode(409);
    }

    @Test
    @DisplayName("Courier with existing login cannot be created")
    public void cannotCreateCourierWithExistingLogin() {

        courier = TestData.randomCourier();

        courierClient.create(courier)
                .then()
                .statusCode(201);

        Courier secondCourier = new Courier(
                courier.getLogin(),
                "anotherPassword",
                "AnotherName"
        );

        courierClient.create(secondCourier)
                .then()
                .statusCode(409);
    }

    @ParameterizedTest(name = "Missing field: {0}")
    @ValueSource(strings = {
            "login",
            "password",
            "firstName"
    })
    @DisplayName("Courier cannot be created without required field")
    public void cannotCreateCourierWithoutRequiredField(String missingField) {

        courier = TestData.randomCourier();

        if (missingField.equals("login")) {
            courier.setLogin(null);
        }

        if (missingField.equals("password")) {
            courier.setPassword(null);
        }

        if (missingField.equals("firstName")) {
            courier.setFirstName(null);
        }

        courierClient.create(courier)
                .then()
                .statusCode(400);
    }
}