import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.example.CreatingCourier;
import org.example.LoginCourier;
import org.example.StepsCreateAndLoginCourier;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.notNullValue;

public class LoginCourierTest {
    public static String login = "uzumaki";
    public static String password = "5421";
    public static String firstName = "Saske";
    @Before
    public void creatingCourier(){
        CreatingCourier creatingCourier = new CreatingCourier(login, password, firstName);
        StepsCreateAndLoginCourier stepsCreateAndLoginCourier = new StepsCreateAndLoginCourier();
        stepsCreateAndLoginCourier.courierCreate(creatingCourier);
    }
    @Test
    @DisplayName("Авторизация курьера")
    @Description("Проверка на возможность авторизации курьера")
    public void courierLogin() {
        LoginCourier loginCourier = new LoginCourier(login, password);
        StepsCreateAndLoginCourier stepsCreateAndLoginCourier = new StepsCreateAndLoginCourier();
        stepsCreateAndLoginCourier.courierLogin(loginCourier);
    }
    @Test
    @DisplayName("Авторизация без логина")
    @Description("Проверка, что авторизация без поля возвращается ошибка")
    public void courierLoginWithoutLogin() {
        LoginCourier loginCourier = new LoginCourier(null, password);
        StepsCreateAndLoginCourier stepsCreateAndLoginCourier = new StepsCreateAndLoginCourier();
        stepsCreateAndLoginCourier.courierLogin(loginCourier)
                .assertThat().statusCode(400)
                .and()
                .body("message", equalTo("Недостаточно данных для входа"));
    }
    @Test
    @DisplayName("Авторизация без пароля")
    @Description("Проверка, что авторизация без поля возвращается ошибка")
    public void courierLoginWithoutPassword() {
        LoginCourier loginCourier = new LoginCourier(login, null);
        StepsCreateAndLoginCourier stepsCreateAndLoginCourier = new StepsCreateAndLoginCourier();
        stepsCreateAndLoginCourier.courierLogin(loginCourier)
                .assertThat().statusCode(400)
                .and()
                .body("message", equalTo("Недостаточно данных для входа"));
    }
    @Test
    @DisplayName("Авторизация с неправильным логином")
    @Description("Проверка на возвращение ошибки при неправильном логине")
    public void courierLoginWithWrongLogin() {
        LoginCourier loginCourier = new LoginCourier("uzumaka", password);
        StepsCreateAndLoginCourier stepsCreateAndLoginCourier = new StepsCreateAndLoginCourier();
        stepsCreateAndLoginCourier.courierLogin(loginCourier)
                .assertThat().statusCode(404)
                .and()
                .body("message", equalTo("Учетная запись не найдена"));
    }
    @Test
    @DisplayName("Авторизация с неправильным паролем")
    @Description("Проверка на возвращение ошибки при неправильном пароле")
    public void courierLoginWithWrongPassword() {
        LoginCourier loginCourier = new LoginCourier(login, "3241");
        StepsCreateAndLoginCourier stepsCreateAndLoginCourier = new StepsCreateAndLoginCourier();
        stepsCreateAndLoginCourier.courierLogin(loginCourier)
                .assertThat().statusCode(404)
                .and()
                .body("message", equalTo("Учетная запись не найдена"));
    }
    @Test
    @DisplayName("Авторизация несуществующего пользователя")
    @Description("Проверка, при авторизации под несуществующим пользователем возвращается ошибка")
    public void courierLoginWithNonExistentCredential () {
        LoginCourier loginCourier = new LoginCourier("kiba", "4356");
        StepsCreateAndLoginCourier stepsCreateAndLoginCourier = new StepsCreateAndLoginCourier();
        stepsCreateAndLoginCourier.courierLogin(loginCourier)
                .assertThat().statusCode(404)
                .and()
                .body("message", equalTo("Учетная запись не найдена"));
    }
    @Test
    @DisplayName("Авторизация с успешным id")
    @Description("Проверка, успешный запрос возвращает id")
    public void courierLoginReturnId() {
        LoginCourier loginCourier = new LoginCourier(login, password);
        StepsCreateAndLoginCourier stepsCreateAndLoginCourier = new StepsCreateAndLoginCourier();
        stepsCreateAndLoginCourier.courierLogin(loginCourier)
                .assertThat().statusCode(200)
                .and()
                .body("id", notNullValue());
    }
    @After
    public void afterCode(){
        StepsCreateAndLoginCourier stepsCreateAndLoginCourier = new StepsCreateAndLoginCourier();
        stepsCreateAndLoginCourier.courierDelete();
    }
}