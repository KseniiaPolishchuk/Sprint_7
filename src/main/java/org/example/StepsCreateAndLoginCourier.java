package org.example;
import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.equalTo;

public class StepsCreateAndLoginCourier {

    @Step("Создание нового курьера")
    public ValidatableResponse courierCreate(CreatingCourier creatingCourier) {
        return given()
                .contentType(ContentType.JSON)
                .body(creatingCourier)
                .post("/api/v1/courier")
                .then();
    }
    @Step("Создание нового курьера с кодом и текстом")
    public ValidatableResponse courierCreateWithCode(CreatingCourier creatingCourier) {
        return given()
                .contentType(ContentType.JSON)
                .body(creatingCourier)
                .post("/api/v1/courier")
                .then()
                .assertThat().statusCode(201)
                .and().body("ok", equalTo(true));
    }
    @Step("Логин курьера")
    public ValidatableResponse courierLogin(LoginCourier loginCourier) {
        return given()
                .contentType(ContentType.JSON)
                .body(loginCourier)
                .when()
                .post("/api/v1/courier/login")
                .then();
    }
    @Step("Удаление курьера")
    public void courierDelete() {
        given()
                .when()
                .delete("/api/v1/courier/:id")
                .then();
    }
}