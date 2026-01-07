package com.bagas.api.tests;

import com.bagas.api.requests.UserRequest;
import com.bagas.api.utils.BaseTest;
import io.qameta.allure.*;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static org.hamcrest.Matchers.*;

@Epic("API Automation")
@Feature("User API")
public class UserPositiveTest extends BaseTest {

    private UserRequest userRequest;

    @BeforeClass(alwaysRun = true)
    public void init() {
        userRequest = new UserRequest(spec);
    }

    @Test(description = "GET list users should return 200 and data not empty")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Positive - GET Users")
    public void getListUsers_shouldReturn200() {
        userRequest.getUsers(2)
                .then()
                .statusCode(200)
                .body("page", equalTo(2))
                .body("data.size()", greaterThan(0))
                .body("data[0].id", notNullValue());
    }

    @Test(description = "GET single user should return 200 and contain user data")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Positive - GET Single User")
    public void getSingleUser_shouldReturn200() {
        userRequest.getSingleUser(2)
                .then()
                .statusCode(200)
                .body("data.id", equalTo(2))
                .body("data.email", notNullValue())
                .body("data.first_name", notNullValue());
    }
}


