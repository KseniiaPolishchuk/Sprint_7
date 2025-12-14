import io.qameta.allure.Description;
import io.restassured.RestAssured;
import org.example.CreatingCourier;
import org.example.StepsCreateAndLoginCourier;
import org.junit.Before;
import org.junit.Test;
import static org.hamcrest.CoreMatchers.equalTo;

public class CreatingCourierTest {
    public static String login = "uzumaki";
    public static String password = "5421";
    public static String firstName = "Saske";
    @Before
    public void setUp() {
        RestAssured.baseURI = "https://qa-scooter.praktikum-services.ru/";
    }
    @Test
    @Description("Проверка, что курьера можно создать")
    public void creatingCourier() {
        CreatingCourier creatingCourier = new CreatingCourier(login, password, firstName);
        StepsCreateAndLoginCourier stepsCreateAndLoginCourier = new StepsCreateAndLoginCourier();
        stepsCreateAndLoginCourier.courierCreate(creatingCourier);
        stepsCreateAndLoginCourier.courierDelete();
    }
    @Test
    @Description("Проверка на невозможность создания двух одинаковых курьеров")
    public void creatingTwoIdenticalCouriers() {
        CreatingCourier creatingCourier = new CreatingCourier(login, password, firstName);
        StepsCreateAndLoginCourier stepsCreateAndLoginCourier = new StepsCreateAndLoginCourier();
        stepsCreateAndLoginCourier.courierCreate(creatingCourier);
        stepsCreateAndLoginCourier.courierCreate(creatingCourier)
                .assertThat().body("message", equalTo("Этот логин уже используется. Попробуйте другой."))
                .and()
                .statusCode(409);
        stepsCreateAndLoginCourier.courierDelete();
    }
    @Test
    @Description("Проверка, что курьера можно создать со всеми обязательными полями")
    public void creatingCourierWithRequiredFields() {
        CreatingCourier creatingCourier = new CreatingCourier(login, password, null);
        StepsCreateAndLoginCourier stepsCreateAndLoginCourier = new StepsCreateAndLoginCourier();
        stepsCreateAndLoginCourier.courierCreate(creatingCourier);
        stepsCreateAndLoginCourier.courierDelete();
    }

    @Test
    @Description("Проверка, что запрос возвращает правильный код и ok:true")
    public void theRequestReturnTheOkTrue() {
        CreatingCourier creatingCourier = new CreatingCourier("chibik", "5213", "uchixa");
        StepsCreateAndLoginCourier stepsCreateAndLoginCourier = new StepsCreateAndLoginCourier();
        stepsCreateAndLoginCourier.courierCreateWithCode(creatingCourier);
        stepsCreateAndLoginCourier.courierDelete();
    }
    @Test
    @Description("Проверка,что если одного из полей нет, возвращается ошибка")
    public void creatingCourierWithoutLogin() {
        CreatingCourier creatingCourier = new CreatingCourier(null, password, firstName);
        StepsCreateAndLoginCourier stepsCreateAndLoginCourier = new StepsCreateAndLoginCourier();
        stepsCreateAndLoginCourier.courierCreate(creatingCourier)
                .assertThat().body("message", equalTo("Недостаточно данных для создания учетной записи"))
                .and()
                .statusCode(400);
    }
    @Test
    @Description("Проверка невозможности создания второго курьера с существующим логином")
    public void creatingCourierTwoIdenticalLogin() {
        CreatingCourier creatingCourier = new CreatingCourier(login, password, firstName);
        StepsCreateAndLoginCourier stepsCreateAndLoginCourier = new StepsCreateAndLoginCourier();
        stepsCreateAndLoginCourier.courierCreate(creatingCourier);
        CreatingCourier creatingCouriertwo = new CreatingCourier(login, "5432", null);
        stepsCreateAndLoginCourier.courierCreate(creatingCouriertwo)
                .assertThat().body("message", equalTo("Этот логин уже используется. Попробуйте другой."))
                .and()
                .statusCode(409);
        stepsCreateAndLoginCourier.courierDelete();
    }
}