package com.bagas.api.utils;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeClass;

import static io.restassured.http.ContentType.JSON;

public class BaseTest {

    protected RequestSpecification spec;

    @BeforeClass(alwaysRun = true)
    public void setup() {
        String baseUrl = ConfigReader.get("base.url");
        String basePath = ConfigReader.get("base.path");
        String apiKey = ConfigReader.get("reqres.api.key");

        RestAssured.baseURI = baseUrl;
        RestAssured.basePath = basePath;

        spec = new RequestSpecBuilder()
                .setContentType(JSON)
                .setAccept(JSON)
                .addHeader("x-api-key", apiKey)
                .addFilter(new AllureRestAssured())
                .log(LogDetail.ALL)
                .build();
    }
}





