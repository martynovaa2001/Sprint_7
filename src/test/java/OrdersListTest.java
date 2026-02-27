import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;

import static java.net.HttpURLConnection.HTTP_NOT_FOUND;
import static java.net.HttpURLConnection.HTTP_OK;
import static org.hamcrest.Matchers.notNullValue;
import static org.hamcrest.CoreMatchers.equalTo;
import static steps.OrderSteps.getOrdersList;
import static steps.OrderSteps.getOrdersListByCourierId;

public class OrdersListTest extends BaseApiTest {

        private static final int NONEXISTENT_COURIER_ID = 999999;

        @Test
        @DisplayName("Подтверждение: API возвращает список заказов при базовом запросе")
        public void shouldReturnOrdersArrayWhenRequestingAllOrders() {
            getOrdersList()
                    .then()
                    .log().ifValidationFails()
                    .statusCode(HTTP_OK)
                    .body("orders", notNullValue());
        }

        @Test
        @DisplayName("Проверка обработки несуществующего курьера: ожидается 404 с детальным сообщением")
        public void shouldReturn404WhenCourierIdDoesNotExist() {
            String expectedErrorMessage = "Курьер с идентификатором " + NONEXISTENT_COURIER_ID + " не найден";

            getOrdersListByCourierId(NONEXISTENT_COURIER_ID)
                    .then()
                    .log().ifValidationFails()
                    .statusCode(HTTP_NOT_FOUND)
                    .body("message", equalTo(expectedErrorMessage));
        }
    }

