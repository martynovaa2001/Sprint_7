import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import model.CourierModel;
import model.CourierModelLogin;
import org.junit.*;

import static data.TestData.LOGIN;
import static data.TestData.PASSWORD;
import static io.restassured.RestAssured.given;
import static java.net.HttpURLConnection.*;
import static org.hamcrest.Matchers.*;
import static steps.CourierSteps.createCourier;
import static steps.CourierSteps.loginCourier;

public class CourierLoginTest extends BaseApiTest{

    private static Integer createdCourierId;
    private String testLogin;

    @Before
    public void setUp() {
        String uniqueLogin = "unit_nanja_" + System.currentTimeMillis();
        CourierModel newCourier = new CourierModel(uniqueLogin, PASSWORD, "Test Courier");
        Response response = createCourier(newCourier);

        response.then()
                .log().all()
                .statusCode(HTTP_CREATED);

        createdCourierId = response.then().extract().path("id");
        this.testLogin = uniqueLogin;
    }

    @After
    public void tearDown() {
        if (createdCourierId != null) {
            given()
                    .pathParam("id", createdCourierId)
                    .when()
                    .delete("/api/v1/courier/{id}")
                    .then()
                    .log().all()
                    .statusCode(HTTP_OK);
        }
    }

    @Test
    @DisplayName("POST /courier/login — successful login returns id")
    public void testCourierCanLogin() {
        CourierModelLogin loginData = new CourierModelLogin(LOGIN, PASSWORD);

            loginCourier(loginData)
                .then()
                .log().all()
                .statusCode(HTTP_OK)
                .body("id", notNullValue());
    }

    @Test
    @DisplayName("POST /courier/login — error when login is missing")
    public void testLoginRequiresAllRequiredFieldsWithoutLogin() {
        CourierModelLogin loginData = new CourierModelLogin(null, PASSWORD);

            loginCourier(loginData)
                .then()
                .log().all()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("POST /courier/login — error when password is missing")
    public void testLoginRequiresAllRequiredFieldsWithoutPassword() {
        CourierModelLogin loginData = new CourierModelLogin(LOGIN, null);

        loginCourier(loginData)
                .then()
                .log().all()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для входа"));
    }
    @Test
    @DisplayName("POST /courier/login — error for incorrect password")
    public void testSystemReturnsErrorIfLoginOrPasswordIncorrect() {
        CourierModelLogin loginData = new CourierModelLogin(LOGIN, "wrong_password");

             loginCourier(loginData)
                .then()
                .log().all()
                .statusCode(HTTP_NOT_FOUND)
                .body("message", equalTo("Учетная запись не найдена"));
    }

    @Test
    @DisplayName("POST /courier/login — error for non-existent user")
    public void testLoginWithNonexistentUserReturnsError() {
        CourierModelLogin loginData = new CourierModelLogin("nonexistent_" + LOGIN, PASSWORD);

             loginCourier(loginData)
                .then()
                .log().all()
                .statusCode(HTTP_NOT_FOUND)
                .body("message", equalTo("Учетная запись не найдена"));
    }
}