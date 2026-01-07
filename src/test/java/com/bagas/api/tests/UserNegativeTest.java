package com.bagas.api.tests;

import com.bagas.api.requests.UserRequest;
import com.bagas.api.utils.BaseTest;
import io.qameta.allure.*;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

@Epic("API Automation")
@Feature("User API")
public class UserNegativeTest extends BaseTest {

    private UserRequest userRequest;

    @BeforeClass(alwaysRun = true)
    public void init() {
        userRequest = new UserRequest(spec);
    }

    @Test(description = "GET single user not found should return 404")
    @Severity(SeverityLevel.NORMAL)
    @Story("Negative - GET User Not Found")
    public void getSingleUser_notFound_shouldReturn404() {
        userRequest.getSingleUser(9999)
                .then()
                .statusCode(404);
    }

    @Test(description = "GET unknown resource not found should return 404")
    @Severity(SeverityLevel.MINOR)
    @Story("Negative - Unknown Endpoint Resource")
    public void getUnknownResource_notFound_shouldReturn404() {
        userRequest.getUnknownResource(9999)
                .then()
                .statusCode(404);
    }
}


