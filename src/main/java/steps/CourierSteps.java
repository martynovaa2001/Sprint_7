package steps;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import model.CourierModel;
import model.CourierModelLogin;

import static io.restassured.RestAssured.given;

public class CourierSteps {

    public static final String COURIER_PATH = "/api/v1/courier";
    public static final String LOGIN_PATH = COURIER_PATH + "/login";

    @Step
    public static Response createCourier(CourierModel courierModel) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(courierModel)
                .when()
                .post(COURIER_PATH)
                .then()
                .extract().response();
    }

    @Step
    public static Response loginCourier(CourierModelLogin courierModelLogin) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(courierModelLogin)
                .when()
                .post(LOGIN_PATH)
                .then()
                .extract().response();
    }

    @Step("Удаление курьера с ID: {courierId}")
    public static Response deleteCourier(Integer courierId) {
        return given()
                .pathParam("courierId", courierId)
                .delete(COURIER_PATH + "/{courierId}");
    }
}
