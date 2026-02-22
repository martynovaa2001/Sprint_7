import data.TestData;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.RestAssured;
import model.OrderModel;
import org.junit.BeforeClass;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;


import static data.TestData.BASE_URI;

import static java.net.HttpURLConnection.HTTP_CREATED;
import static org.hamcrest.Matchers.notNullValue;

@RunWith(Parameterized.class)
public class OrderCreateTest extends BaseApiTest {
    private final List<String> colors;
    public OrderCreateTest(Object colorData) {
        if (colorData == null) {
            this.colors = null;
        } else if (colorData instanceof List) {
            this.colors = (List<String>) colorData;
        } else {
            throw new IllegalArgumentException("Expected List<String> or null, but got: " + colorData.getClass());
        }
    }

    @Parameterized.Parameters(name = "Test with colors: {0}")
    public static Collection<Object[]> testColorVariants() {
        return Arrays.asList(new Object[][]{
                {Arrays.asList("BLACK")},
                {Arrays.asList("GREY")},
                {Arrays.asList("BLACK", "GREY")},
                {null}
        });
    }

    @BeforeClass
    public static void setup() {
        RestAssured.baseURI = BASE_URI;
    }

    @Test
    @DisplayName("Create order with specified colors")
    public void createOrderWithColorVariants() {
        OrderModel order = new OrderModel(
                TestData.FIRSTNAME,
                TestData.LASTNAME,
                TestData.ADDRESS,
                TestData.METRO_STATION,
                TestData.PHONE,
                TestData.RENT_TIME,
                TestData.DELIVERY_DATE,
                TestData.COMMENT,
                colors
        );

        RestAssured.given()
                .contentType("application/json")
                .body(order)
                .when()
                .post("/api/v1/orders")
                .then()
                .statusCode(HTTP_CREATED)
                .body("track", notNullValue());
    }
    @Test
    @DisplayName("Create order without 'color' key")
    public void createOrderWithoutColorKey() {
        OrderModel order = new OrderModel(
                TestData.FIRSTNAME,
                TestData.LASTNAME,
                TestData.ADDRESS,
                TestData.METRO_STATION,
                TestData.PHONE,
                TestData.RENT_TIME,
                TestData.DELIVERY_DATE,
                TestData.COMMENT,
                null
        );

        RestAssured.given()
                .contentType("application/json")
                .body(order)
                .when()
                .post("/api/v1/orders")
                .then()
                .statusCode(HTTP_CREATED)
                .body("track", notNullValue());
        }
    }
