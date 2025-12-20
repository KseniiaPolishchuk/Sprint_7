package org.example;
import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;

import static org.example.Endpoints.*;
import static org.example.StepsCreateAndLoginCourier.requestSpecification;

public class StepsOrder {

    @Step("Создание нового заказа и проверка на содержание track")
    public ValidatableResponse bodyTrack(CreatingOrder creatingOrder) {
        return  requestSpecification()
                .body(creatingOrder)
                .post(CREATE_ORDER)
                .then();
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
                .then();
    }
}
