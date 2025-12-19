import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.example.CreatingOrder;
import org.example.StepsOrder;
import org.junit.After;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import java.util.List;

import static org.hamcrest.CoreMatchers.notNullValue;

@RunWith(Parameterized.class)
public class CreatingOrderTest {
    private List<String> color;
    public CreatingOrderTest(List<String> color) {
        this.color = color;
    }
    @Parameterized.Parameters (name = "Цвет - {0}")
    public static Object[][] getColor() {
        return new Object[][] {
                {List.of("BLACK", "GREY")},
                {List.of("BLACK")},
                {List.of("GREY")},
                {List.of()}
        };
    }

    @Test
    @DisplayName("Создание заказа")
    @Description("Проверка на создание заказа и содержание в теле ответа track")
    public void orderCreate() {
        CreatingOrder creatingOrder = new CreatingOrder(color);
        StepsOrder stepsOrder = new StepsOrder();
        stepsOrder.bodyTrack(creatingOrder)
                .assertThat().statusCode(201)
                .and()
                .body("track", notNullValue());

    }
    @After
    public void afterCode(){
        StepsOrder stepsOrder = new StepsOrder();
        stepsOrder.cancelOrder();
    }

}
