package ru.praktikum.scooter.client;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import ru.praktikum.scooter.model.Order;

import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;

public class OrderClient {

    private static final String ORDERS_PATH = "/api/v1/orders";

    @Step("Create order")
    public Response create(Order order) {
        return given()
                .contentType(JSON)
                .body(order)
                .when()
                .post(ORDERS_PATH);
    }

    @Step("Get orders list")
    public Response getOrders() {
        return given()
                .when()
                .get(ORDERS_PATH);
    }

    @Step("Cancel order")
    public Response cancel(int track) {
        return given()
                .queryParam("track", track)
                .when()
                .put(ORDERS_PATH + "/cancel");
    }
}