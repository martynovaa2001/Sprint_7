import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import model.CourierModel;
import model.CourierModelLogin;
import org.junit.*;
import static data.TestData.LOGIN;
import static data.TestData.PASSWORD;
import static java.net.HttpURLConnection.*;
import static org.hamcrest.Matchers.*;
import static steps.CourierSteps.*;

public class CourierLoginTest extends BaseApiTest{

    String uniqueLogin;
    private static Integer createdCourierId;

    @Before
    public void setUp() {
        uniqueLogin = LOGIN + System.currentTimeMillis();

        CourierModel newCourier = new CourierModel(uniqueLogin, PASSWORD, "Test Courier");
        Response response = createCourier(newCourier);
        response.then()
                .log().all()
                .statusCode(HTTP_CREATED);
    }

    @After
    public void tearDown() {
        if (createdCourierId != null) {
            deleteCourier(createdCourierId);
        }
    }

    @Test
    @DisplayName("POST courier/login — successful login returns id")
    public void testCourierCanLogin() {
        CourierModelLogin loginData = new CourierModelLogin(uniqueLogin, PASSWORD);

        createdCourierId = loginCourier(loginData)
                .then()
                .log().all()
                .statusCode(HTTP_OK)
                .body("id", notNullValue())
                    .extract().path("id");
    }

    @Test
    @DisplayName("POST courier/login — error when login is missing")
    public void testLoginRequiresAllRequiredFieldsWithoutLogin() {
        CourierModelLogin loginData = new CourierModelLogin(null, PASSWORD);

            loginCourier(loginData)
                .then()
                .log().all()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("POST courier/login — error when password is missing")
    public void testLoginRequiresAllRequiredFieldsWithoutPassword() {
        CourierModelLogin loginData = new CourierModelLogin(uniqueLogin, "");

        loginCourier(loginData)
                .then()
                .log().all()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для входа"));
    }
    @Test
    @DisplayName("POST courier/login — error for incorrect password")
    public void testSystemReturnsErrorIfLoginOrPasswordIncorrect() {
        CourierModelLogin loginData = new CourierModelLogin(uniqueLogin, "wrong_password");

             loginCourier(loginData)
                .then()
                .log().all()
                .statusCode(HTTP_NOT_FOUND)
                .body("message", equalTo("Учетная запись не найдена"));
    }

    @Test
    @DisplayName("POST courier/login — error for non-existent user")
    public void testLoginWithNonexistentUserReturnsError() {
        CourierModelLogin loginData = new CourierModelLogin("nonexistent_" + uniqueLogin, PASSWORD);

             loginCourier(loginData)
                .then()
                .log().all()
                .statusCode(HTTP_NOT_FOUND)
                .body("message", equalTo("Учетная запись не найдена"));
    }
}