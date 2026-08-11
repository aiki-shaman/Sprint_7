package ru.praktikum.scooter.client;

import io.restassured.response.Response;
import ru.praktikum.scooter.model.Order;

import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;

public class OrderClient {

    private static final String ORDERS_PATH = "/api/v1/orders";

    public Response create(Order order) {
        return given()
                .contentType(JSON)
                .body(order)
                .when()
                .post(ORDERS_PATH);
    }

    public Response getOrders() {
        return given()
                .when()
                .get(ORDERS_PATH);
    }

    public Response cancel(int track) {
        return given()
                .queryParam("track", track)
                .when()
                .put(ORDERS_PATH + "/cancel");
    }
}