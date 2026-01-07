package com.bagas.api.tests;

import com.bagas.api.requests.UserRequest;
import com.bagas.api.utils.BaseTest;
import io.qameta.allure.*;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static org.hamcrest.Matchers.equalTo;

@Epic("API Automation")
@Feature("User API")
public class UserBoundaryTest extends BaseTest {

    private UserRequest userRequest;

    @BeforeClass(alwaysRun = true)
    public void init() {
        userRequest = new UserRequest(spec);
    }

    @Test(description = "GET users with very large page number should return 200 and empty data")
    @Severity(SeverityLevel.MINOR)
    @Story("Boundary - Page Too Large")
    public void getUsers_pageTooLarge_shouldReturnEmpty() {
        userRequest.getUsers(9999)
                .then()
                .statusCode(200)
                .body("data.size()", equalTo(0));
    }
}




