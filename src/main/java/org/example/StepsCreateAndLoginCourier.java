package org.example;
import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;
import static org.example.Endpoints.*;
import static org.hamcrest.CoreMatchers.equalTo;

public class StepsCreateAndLoginCourier {
    public static RequestSpecification requestSpecification() {
        return given()
                .contentType(ContentType.JSON)
                .baseUri("https://qa-scooter.praktikum-services.ru/");
    }

    @Step("Создание нового курьера")
    public ValidatableResponse courierCreate(CreatingCourier creatingCourier) {
        return  requestSpecification()
                .body(creatingCourier)
                .post(CREATE_COURIER)
                .then();
    }
    @Step("Создание нового курьера с кодом и текстом")
    public ValidatableResponse courierCreateWithCode(CreatingCourier creatingCourier) {
        return  requestSpecification()
                .body(creatingCourier)
                .post(CREATE_COURIER)
                .then()
                .assertThat().statusCode(201)
                .and().body("ok", equalTo(true));
    }
    @Step("Логин курьера")
    public ValidatableResponse courierLogin(LoginCourier loginCourier) {
        return  requestSpecification()
                .body(loginCourier)
                .when()
                .post(LOGIN_COURIER)
                .then();
    }
    @Step("Удаление курьера")
    public void courierDelete() {
                requestSpecification()
                .when()
                .delete(DELETE_COURIER)
                .then();
    }
}