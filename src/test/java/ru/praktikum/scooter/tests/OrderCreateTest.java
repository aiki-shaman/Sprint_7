package ru.praktikum.scooter.tests;

import io.qameta.allure.Feature;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import ru.praktikum.scooter.client.OrderClient;
import ru.praktikum.scooter.model.Order;
import ru.praktikum.scooter.util.TestData;

import java.util.List;
import java.util.stream.Stream;

import static org.hamcrest.Matchers.notNullValue;

@Feature("Order creation")
public class OrderCreateTest extends BaseApiTest {

    private final OrderClient orderClient = new OrderClient();

    private Integer track;

    static Stream<Arguments> colorData() {
        return Stream.of(
                Arguments.of("BLACK", List.of("BLACK")),
                Arguments.of("GREY", List.of("GREY")),
                Arguments.of("BLACK and GREY", List.of("BLACK", "GREY")),
                Arguments.of("Without color", null)
        );
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("colorData")
    @DisplayName("Order can be created with different colors")
    public void orderCanBeCreatedWithDifferentColors(
            String testName,
            List<String> colors
    ) {

        Order order = TestData.orderWithColors(colors);

        Response response = orderClient.create(order);

        track = response.jsonPath().get("track");

        response.then()
                .statusCode(201)
                .body("track", notNullValue());
    }

    @AfterEach
    public void cleanUp() {
        if (track != null) {
            orderClient.cancel(track);
        }
    }
}