import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.example.StepsOrder;
import org.junit.Test;

import static org.hamcrest.CoreMatchers.notNullValue;

public class GetListOrderTest {

    @Test
    @DisplayName("Возвращение списка заказа")
    @Description("Проверка на возвращение в теле ответа списка заказов")
    public void orderGetList() {
        StepsOrder stepsOrder = new StepsOrder();
        stepsOrder.getList()
                .statusCode(200)
                .and()
                .assertThat().body("orders", notNullValue());
    }
}
