package ru.praktikum.scooter.tests;

import io.qameta.allure.Feature;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import ru.praktikum.scooter.client.CourierClient;
import ru.praktikum.scooter.model.Courier;
import ru.praktikum.scooter.model.CourierCredentials;
import ru.praktikum.scooter.util.TestData;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

@Feature("Courier login")
public class CourierLoginTest extends BaseApiTest {

    private final CourierClient courierClient = new CourierClient();

    private Courier courier;

    @BeforeEach
    public void createCourier() {

        courier = TestData.randomCourier();

        courierClient.create(courier)
                .then()
                .statusCode(201)
                .body("ok", equalTo(true));
    }

    @AfterEach
    public void cleanUp() {
        courierClient.safeDelete(courier);
    }

    @Test
    @DisplayName("Courier can log in")
    public void courierCanLogin() {

        CourierCredentials credentials =
                new CourierCredentials(
                        courier.getLogin(),
                        courier.getPassword()
                );

        courierClient.login(credentials)
                .then()
                .statusCode(200)
                .body("id", notNullValue());
    }

    @ParameterizedTest(name = "Missing field: {0}")
    @ValueSource(strings = {
            "login",
            "password"
    })
    @DisplayName("Login requires all required fields")
    public void loginWithoutRequiredFieldReturnsError(String missingField) {

        String login = courier.getLogin();
        String password = courier.getPassword();

        if (missingField.equals("login")) {
            login = null;
        }

        if (missingField.equals("password")) {
            password = null;
        }

        CourierCredentials credentials =
                new CourierCredentials(login, password);

        courierClient.login(credentials)
                .then()
                .statusCode(400)
                .body(
                        "message",
                        equalTo("Недостаточно данных для входа")
                );
    }

    @Test
    @DisplayName("Wrong password returns error")
    public void wrongPasswordReturnsError() {

        CourierCredentials credentials =
                TestData.credentialsWithWrongPassword(courier);

        courierClient.login(credentials)
                .then()
                .statusCode(404)
                .body(
                        "message",
                        equalTo("Учетная запись не найдена")
                );
    }

    @Test
    @DisplayName("Wrong login returns error")
    public void wrongLoginReturnsError() {

        CourierCredentials credentials =
                new CourierCredentials(
                        "wrong_" + courier.getLogin(),
                        courier.getPassword()
                );

        courierClient.login(credentials)
                .then()
                .statusCode(404)
                .body(
                        "message",
                        equalTo("Учетная запись не найдена")
                );
    }

    @Test
    @DisplayName("Non-existent courier cannot log in")
    public void nonexistentCourierCannotLogin() {

        CourierCredentials credentials =
                TestData.nonexistentCourierCredentials();

        courierClient.login(credentials)
                .then()
                .statusCode(404)
                .body(
                        "message",
                        equalTo("Учетная запись не найдена")
                );
    }
}