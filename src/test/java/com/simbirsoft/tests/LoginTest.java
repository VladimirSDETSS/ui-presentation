package com.simbirsoft.tests;

import com.simbirsoft.helpers.ParameterProvider;
import com.simbirsoft.pages.LoginPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@DisplayName("Тестирование страницы авторизации")
public class LoginTest extends BaseTest {

    enum ERROR_LOGIN_DATA {
        EMPTY_USERNAME("", ParameterProvider.get("password.all"), "Epic sadface: Username is required"),
        EMPTY_PASSWORD(ParameterProvider.get("username.standard"), "", "Epic sadface: Password is required"),
        EMPTY_ALL_PARAMS("","","Epic sadface: Username is required");

        ERROR_LOGIN_DATA(String username, String password, String errorMessage) {
            this.username = username;
            this.password = password;
            this.errorMessage = errorMessage;
        }

        final String username;
        final String password;
        final String errorMessage;
    }

    @Test
    @DisplayName("Успешная авторизация пользователя")
    void successLoginStandardUserCheck() {
        new LoginPage(driver, waiter)
                .sendLogin(ParameterProvider.get("username.standard"))
                .sendPassword(ParameterProvider.get("password.all"))
                .clickLoginButton();

        assertThat(driver.getCurrentUrl())
                .as("Не открылась страница с инвентарем")
                .contains(ParameterProvider.get("inventory.url"));
    }


    @ParameterizedTest(name = "Когда {0}")
    @EnumSource(ERROR_LOGIN_DATA.class)
    @DisplayName("Ошибка авторизации")
    void errorLoginCheck(ERROR_LOGIN_DATA data) {
        var errorMessage = new LoginPage(driver, waiter)
                .sendLogin(data.username)
                .sendPassword(data.password)
                .clickLoginButton()
                .getErrorMessage();

        assertThat(errorMessage)
                .as("Не верно отображается сообщение об ошибке")
                .isEqualTo(data.errorMessage);
    }
}
