package steps;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import model.Order;
import model.OrderModel;

import static io.restassured.RestAssured.given;

public class OrderSteps {

    private static final String ORDERS_PATH = "/api/v1/orders";

    @Step ("Получить список заказов")
    public static Response getOrdersList() {
        return given()
                .when()
                .get(ORDERS_PATH)
                .then()
                .extract().response();
    }

    @Step ("Получить список заказов по ID курьера")
    public static Response getOrdersListByCourierId(int courierId) {
        return given()
                .queryParam("courierId", courierId)
                .when()
                .get(ORDERS_PATH)
                .then()
                .extract().response();
    }

    @Step ("Создать заказ")
    public static Response createOrder(OrderModel order) {
        return given()
                .queryParam("order", order)
                .contentType(ContentType.JSON)
                .post(ORDERS_PATH)
                .then()
                .extract().response();
    }
}

