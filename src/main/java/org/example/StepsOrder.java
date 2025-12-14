package org.example;
import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;
import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.notNullValue;

public class StepsOrder {

    @Step("Создание нового заказа")
    public ValidatableResponse orderCreate(CreatingOrder creatingOrder) {
        return given()
                .body(creatingOrder)
                .post("/api/v1/orders")
                .then();

    }
    @Step("Создание нового заказа и проверка на содержание track")
    public ValidatableResponse bodyTrack(CreatingOrder creatingOrder) {
        return given()
                .body(creatingOrder)
                .post("/api/v1/orders")
                .then()
                .assertThat().body("track", notNullValue())
                .and()
                .statusCode(201);
    }
}
