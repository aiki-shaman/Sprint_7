package ru.praktikum.scooter.client;

import io.restassured.response.Response;
import ru.praktikum.scooter.model.Courier;
import ru.praktikum.scooter.model.CourierCredentials;

import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;

public class CourierClient {

    private static final String COURIER_PATH = "/api/v1/courier";
    private static final String LOGIN_PATH = "/api/v1/courier/login";

    public Response create(Courier courier) {
        return given()
                .contentType(JSON)
                .body(courier)
                .when()
                .post(COURIER_PATH);
    }

    public Response login(CourierCredentials credentials) {
        return given()
                .contentType(JSON)
                .body(credentials)
                .when()
                .post(LOGIN_PATH);
    }

    public Response delete(int courierId) {
        return given()
                .when()
                .delete(COURIER_PATH + "/" + courierId);
    }

    public void safeDelete(Courier courier) {

        if (courier == null
                || courier.getLogin() == null
                || courier.getPassword() == null) {
            return;
        }

        CourierCredentials credentials =
                new CourierCredentials(
                        courier.getLogin(),
                        courier.getPassword()
                );

        Response response = login(credentials);

        if (response.statusCode() == 200) {

            Integer courierId =
                    response.jsonPath().get("id");

            if (courierId != null) {
                delete(courierId);
            }
        }
    }
}