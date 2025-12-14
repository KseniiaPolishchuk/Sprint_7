import io.qameta.allure.Description;
import io.restassured.RestAssured;
import org.example.CreatingOrder;
import org.example.StepsOrder;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import java.util.List;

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
    @Before
    public void setUp() {
        RestAssured.baseURI = "https://qa-scooter.praktikum-services.ru/";
    }
    @Test
    @Description("Проверка на создание заказа")
    public void orderCreate() {
        CreatingOrder creatingOrder = new CreatingOrder(color);
        StepsOrder stepsOrder = new StepsOrder();
        stepsOrder.orderCreate(creatingOrder);

    }
    @Test
    @Description("Проверка на содержание в теле ответа track")
    public void trackBody() {
        CreatingOrder creatingOrder = new CreatingOrder(color);
        StepsOrder stepsOrder = new StepsOrder();
        stepsOrder.bodyTrack(creatingOrder);

    }

}
