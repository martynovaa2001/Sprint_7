import io.qameta.allure.Step;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import model.CourierModel;
import org.junit.*;
import static data.TestData.*;
import static io.restassured.RestAssured.given;
import static java.net.HttpURLConnection.*;
import static org. hamcrest.Matchers.*;
import static steps.CourierSteps.createCourier;

public class CourierCreateTest extends BaseApiTest {

    private Integer createdCourierId;

    @Step("Создание курьера с логином: {login}")
    private Response createCourierWithLogin(String login, String password, String firstName) {
        CourierModel courier = new CourierModel(login, password, firstName);
        return createCourier(courier);
    }

    @Step("Удаление курьера с ID: {courierId}")
    private Response deleteCourier(Integer courierId) {
        return given()
                .pathParam("courierId", courierId)
                .delete("/api/v1/courier/{courierId}");
    }

    @Test
    @DisplayName("POST /courier — successful courier creation")
    public void testCourierCreateSuccess() {
        CourierModel courier = new CourierModel(LOGIN, PASSWORD, FIRSTNAME);

        createCourier(courier)
                .then()
                .log().all()
                .statusCode(HTTP_CREATED)
                .body("ok", equalTo(true));
    }

    @Test
    @DisplayName("POST /courier — cannot create duplicate courier")
    public void testCannotTwoIdenticalCourierCreate() {
        String uniqueLogin = LOGIN + System.currentTimeMillis();
        CourierModel courier = new CourierModel(uniqueLogin, PASSWORD, FIRSTNAME);

        createCourier(courier)
                .then()
                .log().all()
                .statusCode(HTTP_CREATED)
                .body("ok", equalTo(true));

        createCourier(courier)
                .then()
                .log().all()
                .statusCode(HTTP_CONFLICT)
                .body("message", containsString("Этот логин уже используется"));
    }

    @Test
    @DisplayName("POST /courier — cannot create courier without login")
    public void testCannotCourierCreateWithOutLogin() {
        CourierModel courier = new CourierModel(null, PASSWORD, FIRSTNAME);

        createCourier(courier)
                .then()
                .log().all()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

    @Test
    @DisplayName("POST /courier — cannot create courier without password")
    public void testCannotCourierCreateWithOutPassword() {
        CourierModel courier = new CourierModel(LOGIN, null, FIRSTNAME);

        createCourier(courier)
                .then()
                .log().all()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

    @After
    @Step("Очистка тестовых данных: удаление курьера с ID={createdCourierId}")
    public void cleanUp() {
        if (createdCourierId != null) {
            deleteCourier(createdCourierId)
                    .then()
                    .statusCode(HTTP_OK);
        }
    }
}
