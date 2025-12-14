import io.qameta.allure.Description;
import io.restassured.RestAssured;
import org.example.CreatingCourier;
import org.example.LoginCourier;
import org.example.StepsCreateAndLoginCourier;
import org.junit.Before;
import org.junit.Test;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.notNullValue;

public class LoginCourierTest {
    public static String login = "uzumaki";
    public static String password = "5421";
    public static String firstName = "Saske";
    @Before
    public void setUp() {
        RestAssured.baseURI = "https://qa-scooter.praktikum-services.ru/";
    }
    @Test
    @Description("Проверка на возможность авторизации курьера")
    public void courierLogin() {
        CreatingCourier creatingCourier = new CreatingCourier(login, password, firstName);
        LoginCourier loginCourier = new LoginCourier(login, password);
        StepsCreateAndLoginCourier stepsCreateAndLoginCourier = new StepsCreateAndLoginCourier();
        stepsCreateAndLoginCourier.courierCreate(creatingCourier);
        stepsCreateAndLoginCourier.courierLogin(loginCourier);
        stepsCreateAndLoginCourier.courierDelete();
    }
    @Test
    @Description("Проверка, что авторизация без поля возвращается ошибка")
    public void courierLoginWithoutLogin() {
        CreatingCourier creatingCourier = new CreatingCourier(login, password, firstName);
        LoginCourier loginCourier = new LoginCourier(null, password);
        StepsCreateAndLoginCourier stepsCreateAndLoginCourier = new StepsCreateAndLoginCourier();
        stepsCreateAndLoginCourier.courierCreate(creatingCourier);
        stepsCreateAndLoginCourier.courierLogin(loginCourier)
                .assertThat().body("message", equalTo("Недостаточно данных для входа"))
                .and()
                .statusCode(400);
        stepsCreateAndLoginCourier.courierDelete();
    }
    @Test
    @Description("Проверка на возвращение ошибки при неправильном логине")
    public void courierLoginWithWrongLogin() {
        CreatingCourier creatingCourier = new CreatingCourier(login, password, firstName);
        LoginCourier loginCourier = new LoginCourier("uzumaka", password);
        StepsCreateAndLoginCourier stepsCreateAndLoginCourier = new StepsCreateAndLoginCourier();
        stepsCreateAndLoginCourier.courierCreate(creatingCourier);
        stepsCreateAndLoginCourier.courierLogin(loginCourier)
                .assertThat().body("message", equalTo("Учетная запись не найдена"))
                .and()
                .statusCode(404);
        stepsCreateAndLoginCourier.courierDelete();
    }
    @Test
    @Description("Проверка, при авторизации под несуществующим пользователем возвращается ошибка")
    public void courierLoginWithNonExistentCredential () {
        LoginCourier loginCourier = new LoginCourier("kiba", "4356");
        StepsCreateAndLoginCourier stepsCreateAndLoginCourier = new StepsCreateAndLoginCourier();
        stepsCreateAndLoginCourier.courierLogin(loginCourier)
                .assertThat().body("message", equalTo("Учетная запись не найдена"))
                .and()
                .statusCode(404);
        stepsCreateAndLoginCourier.courierDelete();
    }
    @Test
    @Description("Проверка, успешный запрос возвращает id")
    public void courierLoginReturnId() {
        CreatingCourier creatingCourier = new CreatingCourier(login, password, firstName);
        LoginCourier loginCourier = new LoginCourier(login, password);
        StepsCreateAndLoginCourier stepsCreateAndLoginCourier = new StepsCreateAndLoginCourier();
        stepsCreateAndLoginCourier.courierCreate(creatingCourier);
        stepsCreateAndLoginCourier.courierLogin(loginCourier)
                .assertThat().body("id", notNullValue())
                .and()
                .statusCode(200);
        stepsCreateAndLoginCourier.courierDelete();
    }
}