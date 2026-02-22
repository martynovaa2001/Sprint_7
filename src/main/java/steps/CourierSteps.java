package steps;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import model.CourierModel;
import model.CourierModelLogin;

import static io.restassured.RestAssured.given;

public class CourierSteps {

    public static final String CREATE_PATH = "/api/v1/courier";

    public static Response createCourier(CourierModel courierModel) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(courierModel)
                .when()
                .post(CREATE_PATH)
                .then()
                .extract().response();
    }

    public static Response loginCourier(CourierModelLogin courierModelLogin) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(courierModelLogin)
                .when()
                .post(CREATE_PATH)
                .then()
                .extract().response();
    }

}
