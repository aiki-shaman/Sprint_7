package ru.praktikum.scooter.tests;

import io.qameta.allure.Feature;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.praktikum.scooter.client.OrderClient;

import java.util.List;

import static org.hamcrest.Matchers.instanceOf;

@Feature("Orders list")
public class OrderListTest extends BaseApiTest {

    private final OrderClient orderClient = new OrderClient();

    @Test
    @DisplayName("Response contains orders list")
    public void ordersListIsReturned() {

        orderClient.getOrders()
                .then()
                .statusCode(200)
                .body("orders", instanceOf(List.class));
    }
}