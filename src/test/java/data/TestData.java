package data;

public class TestData {
    public static final String BASE_URI = "https://qa-scooter.praktikum-services.ru";
    // Генерируем уникальные данные для тестового курьера
    public static final String LOGIN = "unit_nanja_" + System.currentTimeMillis();
    public static final String PASSWORD = "1254";
    public static final String FIRSTNAME = "sashka";

    // Генерируем уникальные данные для создания заказа
    public static final String LASTNAME = "Testov";
    public static final String ADDRESS = "Test Street 123";
    public static final String METRO_STATION = "1"; // ID станции метро
    public static final String PHONE = "+79991234567";
    public static final int RENT_TIME = 2; // дней
    public static final String DELIVERY_DATE = "2026-02-28";
    public static final String COMMENT = "Оставьте у двери";
}
