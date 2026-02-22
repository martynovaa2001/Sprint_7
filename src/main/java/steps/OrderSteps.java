package steps;

import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class OrderSteps {

    private static final String ORDERS_PATH = "/api/v1/orders";

    public static Response getOrdersList() {
        return given()
                .when()
                .get(ORDERS_PATH)
                .then()
                .extract().response();
    }

    public static Response getOrdersListByCourierId(int courierId) {
        return given()
                .queryParam("courierId", courierId)
                .when()
                .get(ORDERS_PATH)
                .then()
                .extract().response();
    }
}

