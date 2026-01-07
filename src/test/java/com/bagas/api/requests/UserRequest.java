package com.bagas.api.requests;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class UserRequest {

    private final RequestSpecification spec;

    public UserRequest(RequestSpecification spec) {
        this.spec = spec;
    }

    public Response getUsers(int page) {
        return given()
                .spec(spec)
                .queryParam("page", page)
                .when()
                .get("/users");
    }

    public Response getSingleUser(int id) {
        return given()
                .spec(spec)
                .when()
                .get("/users/{id}", id);
    }

    // Negative tambahan yang stabil (GET doang, pasti 404 kalau id ga ada)
    public Response getUnknownResource(int id) {
        return given()
                .spec(spec)
                .when()
                .get("/unknown/{id}", id);
    }
}


