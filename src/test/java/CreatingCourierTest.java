import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.example.CreatingCourier;
import org.example.StepsCreateAndLoginCourier;
import org.junit.After;
import org.junit.Test;
import static org.hamcrest.CoreMatchers.equalTo;

public class CreatingCourierTest {
    public static String login = "uzumaki";
    public static String password = "5421";
    public static String firstName = "Saske";

    @Test
    @DisplayName("Создание курьера")
    @Description("Проверка, что курьера можно создать")
    public void creatingCourier() {
        CreatingCourier creatingCourier = new CreatingCourier(login, password, firstName);
        StepsCreateAndLoginCourier stepsCreateAndLoginCourier = new StepsCreateAndLoginCourier();
        stepsCreateAndLoginCourier.courierCreate(creatingCourier);
    }
    @Test
    @DisplayName("Создание двух одинаковых курьеров")
    @Description("Проверка на невозможность создания двух одинаковых курьеров")
    public void creatingTwoIdenticalCouriers() {
        CreatingCourier creatingCourier = new CreatingCourier(login, password, firstName);
        StepsCreateAndLoginCourier stepsCreateAndLoginCourier = new StepsCreateAndLoginCourier();
        stepsCreateAndLoginCourier.courierCreate(creatingCourier);
        stepsCreateAndLoginCourier.courierCreate(creatingCourier)
                .statusCode(409)
                .and()
                .assertThat().body("message", equalTo("Этот логин уже используется. Попробуйте другой."));
    }
    @Test
    @DisplayName("Обязательные поля в создании курьера")
    @Description("Проверка, что курьера можно создать со всеми обязательными полями")
    public void creatingCourierWithRequiredFields() {
        CreatingCourier creatingCourier = new CreatingCourier(login, password, null);
        StepsCreateAndLoginCourier stepsCreateAndLoginCourier = new StepsCreateAndLoginCourier();
        stepsCreateAndLoginCourier.courierCreate(creatingCourier);
    }

    @Test
    @DisplayName("Правильный код и ответ")
    @Description("Проверка, что запрос возвращает правильный код и ok:true")
    public void theRequestReturnTheOkTrue() {
        CreatingCourier creatingCourier = new CreatingCourier("chibas", "5213", "uchixa");
        StepsCreateAndLoginCourier stepsCreateAndLoginCourier = new StepsCreateAndLoginCourier();
        stepsCreateAndLoginCourier.courierCreateWithCode(creatingCourier)
                .assertThat().statusCode(201)
                .and().body("ok", equalTo(true));
    }
    @Test
    @DisplayName("Отсутствие одного из полей - пароль")
    @Description("Проверка,что если одного из полей нет, возвращается ошибка")
    public void creatingCourierWithoutPassword() {
        CreatingCourier creatingCourier = new CreatingCourier(login, null, firstName);
        StepsCreateAndLoginCourier stepsCreateAndLoginCourier = new StepsCreateAndLoginCourier();
        stepsCreateAndLoginCourier.courierCreate(creatingCourier)
                .assertThat().statusCode(400)
                .and()
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }
    @Test
    @DisplayName("Отсутствие одного из полей - логин")
    @Description("Проверка,что если одного из полей нет, возвращается ошибка")
    public void creatingCourierWithoutLogin() {
        CreatingCourier creatingCourier = new CreatingCourier(null, password, firstName);
        StepsCreateAndLoginCourier stepsCreateAndLoginCourier = new StepsCreateAndLoginCourier();
        stepsCreateAndLoginCourier.courierCreate(creatingCourier)
                .assertThat().statusCode(400)
                .and()
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }
    @Test
    @DisplayName("Существующий логин")
    @Description("Проверка невозможности создания второго курьера с существующим логином")
    public void creatingCourierTwoIdenticalLogin() {
        CreatingCourier creatingCourier = new CreatingCourier(login, password, firstName);
        StepsCreateAndLoginCourier stepsCreateAndLoginCourier = new StepsCreateAndLoginCourier();
        stepsCreateAndLoginCourier.courierCreate(creatingCourier);
        CreatingCourier creatingCouriertwo = new CreatingCourier(login, "5432", null);
        stepsCreateAndLoginCourier.courierCreate(creatingCouriertwo)
                .assertThat().statusCode(409)
                .and()
                .body("message", equalTo("Этот логин уже используется. Попробуйте другой."));
    }
    @After
    public void afterCode(){
        StepsCreateAndLoginCourier stepsCreateAndLoginCourier = new StepsCreateAndLoginCourier();
        stepsCreateAndLoginCourier.courierDelete();
    }
}