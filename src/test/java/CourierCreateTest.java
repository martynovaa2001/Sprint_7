import io.qameta.allure.junit4.DisplayName;
import model.CourierModel;
import org.junit.*;
import static data.TestData.*;
import static java.net.HttpURLConnection.*;
import static org. hamcrest.Matchers.*;
import static steps.CourierSteps.createCourier;

public class CourierCreateTest extends BaseApiTest {

    String uniqueLogin = LOGIN + System.currentTimeMillis();

    @Test
    @DisplayName("POST courier — successful courier creation")
    public void testCourierCreateSuccess() {
        CourierModel courier = new CourierModel(uniqueLogin, PASSWORD, FIRSTNAME);

        createCourier(courier)
                .then()
                .log().all()
                .statusCode(HTTP_CREATED)
                .body("ok", equalTo(true));
    }

    @Test
    @DisplayName("POST courier — cannot create duplicate courier")
    public void testCannotTwoIdenticalCourierCreate() {
        String  uniqueSecondLogin = LOGIN + System.currentTimeMillis();
        CourierModel courier = new CourierModel(uniqueSecondLogin, PASSWORD, FIRSTNAME);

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
    @DisplayName("POST courier — cannot create courier without login")
    public void testCannotCourierCreateWithOutLogin() {
        CourierModel courier = new CourierModel(null, PASSWORD, FIRSTNAME);

        createCourier(courier)
                .then()
                .log().all()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

    @Test
    @DisplayName("POST courier — cannot create courier without password")
    public void testCannotCourierCreateWithOutPassword() {
        CourierModel courier = new CourierModel(uniqueLogin, null, FIRSTNAME);

        createCourier(courier)
                .then()
                .log().all()
                .statusCode(HTTP_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }


}
