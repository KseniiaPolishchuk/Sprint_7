package org.example;
import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;

import static org.example.Endpoints.*;
import static org.example.StepsCreateAndLoginCourier.requestSpecification;
import static org.hamcrest.CoreMatchers.notNullValue;

public class StepsOrder {

    @Step("Создание нового заказа и проверка на содержание track")
    public ValidatableResponse bodyTrack(CreatingOrder creatingOrder) {
        return  requestSpecification()
                .body(creatingOrder)
                .post(CREATE_ORDER)
                .then()
                .assertThat().statusCode(201)
                .and()
                .body("track", notNullValue());

    }
    @Step("Отмена заказа")
    public ValidatableResponse cancelOrder() {
        return  requestSpecification()
                .when()
                .put(DELETE_ORDER)
                .then();

    }
    @Step("Создание нового заказа и проверка на содержание track")
    public ValidatableResponse getList() {
        return  requestSpecification()
                .get(GET_LIST_ORDER)
                .then()
                .statusCode(200)
                .and()
                .assertThat().body("orders", notNullValue());


    }
}
